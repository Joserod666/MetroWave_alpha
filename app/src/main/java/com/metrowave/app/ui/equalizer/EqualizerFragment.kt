package com.metrowave.app.ui.equalizer

import android.media.audiofx.BassBoost
import android.media.audiofx.Equalizer
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.SeekBar
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.google.android.material.chip.Chip
import com.metrowave.app.MainActivity
import com.metrowave.app.R
import com.metrowave.app.databinding.FragmentEqualizerBinding

class EqualizerFragment : Fragment() {

    private var _binding: FragmentEqualizerBinding? = null
    private val binding get() = _binding!!

    private var equalizer: Equalizer? = null
    private var bassBoost: BassBoost? = null
    private val bandSeekBars = mutableListOf<SeekBar>()
    private val bandDbLabels = mutableListOf<TextView>()
    private var selectedPreset = 0

    private val presetNames = listOf("Flat", "Bass Boost", "Rock", "Pop", "Jazz", "Classical", "Vocal")
    // dB values × 100 (millibels) per band [60Hz, 230Hz, 910Hz, 3.6kHz, 14kHz]
    private val presets = listOf(
        intArrayOf(0,     0,    0,    0,    0),
        intArrayOf(800,   500,  -100, -100, -200),
        intArrayOf(500,   300,  -100, 300,  400),
        intArrayOf(-100,  200,  400,  300,  -100),
        intArrayOf(300,  -100,  200,  -100, 300),
        intArrayOf(400,   300,  -100, 200,  300),
        intArrayOf(-200, -200,  400,  500,  200)
    )
    private val freqLabels = listOf("60Hz", "230Hz", "910Hz", "3.6k", "14k")

    override fun onCreateView(i: LayoutInflater, c: ViewGroup?, s: Bundle?): View {
        _binding = FragmentEqualizerBinding.inflate(i, c, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.btnBack.setOnClickListener { requireActivity().onBackPressed() }
        initEqualizer()
        setupPresetChips()
        setupBassBoost()
    }

    private fun initEqualizer() {
        val sessionId = (requireActivity() as? MainActivity)?.musicService?.audioSessionId ?: 0
        try {
            equalizer = Equalizer(0, sessionId).apply { enabled = true }
        } catch (e: Exception) { return }

        val eq        = equalizer ?: return
        val numBands  = eq.numberOfBands.toInt()
        val range     = eq.bandLevelRange
        val minLevel  = range[0]
        val maxLevel  = range[1]

        binding.llBands.removeAllViews()
        bandSeekBars.clear()
        bandDbLabels.clear()

        for (i in 0 until numBands.coerceAtMost(5)) {
            val bandView = LayoutInflater.from(requireContext())
                .inflate(R.layout.item_eq_band, binding.llBands, false)

            val tvFreq  = bandView.findViewById<TextView>(R.id.tvFreq)
            val tvDb    = bandView.findViewById<TextView>(R.id.tvDb)
            val seekBar = bandView.findViewById<SeekBar>(R.id.seekBand)

            tvFreq.text  = freqLabels.getOrElse(i) { "${i+1}" }
            seekBar.max  = maxLevel - minLevel
            val current  = eq.getBandLevel(i.toShort())
            seekBar.progress = (current - minLevel).coerceIn(0, seekBar.max)
            tvDb.text    = "${current / 100} dB"

            bandSeekBars.add(seekBar)
            bandDbLabels.add(tvDb)

            val idx = i
            seekBar.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
                override fun onProgressChanged(sb: SeekBar?, progress: Int, fromUser: Boolean) {
                    if (fromUser) {
                        val lvl = (minLevel + progress).toShort()
                        eq.setBandLevel(idx.toShort(), lvl)
                        tvDb.text = "${lvl / 100} dB"
                        selectedPreset = -1
                        updateChipSelection()
                    }
                }
                override fun onStartTrackingTouch(sb: SeekBar?) {}
                override fun onStopTrackingTouch(sb: SeekBar?) {}
            })

            binding.llBands.addView(bandView)
        }
    }

    private fun setupPresetChips() {
        val cg = binding.chipGroupPresets
        cg.removeAllViews()
        presetNames.forEachIndexed { idx, name ->
            val chip = Chip(requireContext()).apply {
                text        = name
                isCheckable = true
                isChecked   = idx == 0
                textSize    = 11f
                chipStrokeWidth = 1f
                setOnClickListener { applyPreset(idx) }
            }
            styleChip(chip, idx == 0)
            cg.addView(chip)
        }
        applyPreset(0)
    }

    private fun applyPreset(idx: Int) {
        selectedPreset = idx
        val eq    = equalizer ?: return
        val range = eq.bandLevelRange
        val min   = range[0]; val max = range[1]

        presets[idx].forEachIndexed { i, db ->
            if (i >= bandSeekBars.size) return@forEachIndexed
            val lvl = db.toShort().coerceIn(min, max)
            eq.setBandLevel(i.toShort(), lvl)
            bandSeekBars[i].progress = (lvl - min).coerceIn(0, bandSeekBars[i].max)
            bandDbLabels[i].text     = "${lvl / 100} dB"
        }
        updateChipSelection()
    }

    private fun updateChipSelection() {
        val cg = binding.chipGroupPresets
        for (i in 0 until cg.childCount) {
            styleChip(cg.getChildAt(i) as? Chip ?: continue, i == selectedPreset)
        }
    }

    private fun styleChip(chip: Chip, active: Boolean) {
        val ctx = chip.context
        chip.setChipBackgroundColorResource(if (active) R.color.accent_blue else R.color.glass_bg)
        chip.setTextColor(ctx.getColor(R.color.text_primary))
        chip.setChipStrokeColorResource(R.color.glass_border)
    }

    private fun setupBassBoost() {
        val sessionId = (requireActivity() as? MainActivity)?.musicService?.audioSessionId ?: 0
        try {
            bassBoost = BassBoost(0, sessionId).apply { enabled = true }
        } catch (e: Exception) { return }

        binding.seekBassBoost.max      = 1000
        binding.seekBassBoost.progress = bassBoost?.roundedStrength?.toInt() ?: 0
        binding.tvBassValue.text       = "${bassBoost?.roundedStrength ?: 0}"

        binding.seekBassBoost.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(sb: SeekBar?, progress: Int, fromUser: Boolean) {
                if (fromUser) {
                    bassBoost?.setStrength(progress.toShort())
                    binding.tvBassValue.text = "$progress"
                }
            }
            override fun onStartTrackingTouch(sb: SeekBar?) {}
            override fun onStopTrackingTouch(sb: SeekBar?) {}
        })
    }

    override fun onDestroyView() {
        equalizer?.release()
        bassBoost?.release()
        _binding = null
        super.onDestroyView()
    }
}
