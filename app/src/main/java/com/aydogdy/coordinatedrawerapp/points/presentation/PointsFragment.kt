package com.aydogdy.coordinatedrawerapp.points.presentation

import android.os.Build
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.core.os.bundleOf
import androidx.recyclerview.widget.LinearLayoutManager
import com.aydogdy.coordinatedrawerapp.App
import com.aydogdy.coordinatedrawerapp.R
import com.aydogdy.coordinatedrawerapp.common.domain.model.PointXY
import com.aydogdy.coordinatedrawerapp.common.utils.FileSaveUtils
import com.aydogdy.coordinatedrawerapp.databinding.FragmentPointsBinding
import moxy.MvpAppCompatFragment
import moxy.ktx.moxyPresenter
import javax.inject.Inject
import javax.inject.Provider

class PointsFragment: MvpAppCompatFragment(), PointsView {

    @Inject lateinit var presenterProvider: Provider<PointsPresenter>
    private val presenter by moxyPresenter { presenterProvider.get() }

    private var _binding: FragmentPointsBinding? = null
    private val binding get() = _binding!!

    private val adapter = PointsAdapter()

    override fun onCreate(b: Bundle?) {
        App.appComponent.inject(this)
        super.onCreate(b)
    }

    override fun onCreateView(inflater: LayoutInflater, c: ViewGroup?, b: Bundle?): View {
        _binding = FragmentPointsBinding.inflate(inflater, c, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.rv.layoutManager = LinearLayoutManager(requireContext())
        binding.rv.adapter = adapter

        val list: List<PointXY> = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            requireArguments().getParcelableArrayList(ARG_LIST, PointXY::class.java) ?: emptyList()
        } else {
            @Suppress("DEPRECATION")
            requireArguments().getParcelableArrayList<PointXY>(ARG_LIST) ?: emptyList()
        }

        binding.root.postDelayed({
            presenter.setData(list)
        }, 500)

        binding.cbSmooth.setOnCheckedChangeListener { _, isChecked -> presenter.onSmoothChanged(isChecked) }
        binding.btnSave.setOnClickListener {
            val bmp = binding.graphView.exportBitmap()
            val path = FileSaveUtils.saveBitmapToPictures(requireContext(), bmp, "points_${System.currentTimeMillis()}.png")
            if (path != null) notifySaved(path) else showError(getString(R.string.couldnt_save))
        }
        binding.recenter.setOnClickListener {
            presenter.recenter()
        }
    }

    override fun showPoints(list: List<PointXY>) {
        adapter.submitList(list)
        binding.graphView.setPoints(list)
    }

    override fun applySmooth(smooth: Boolean) {
        binding.graphView.setSmoothEnabled(smooth)
    }

    override fun notifySaved(path: String) {
        Toast.makeText(requireContext(),
            getString(R.string.saved_placeholder, path), Toast.LENGTH_LONG).show()
    }

    override fun showError(message: String) {
        Toast.makeText(requireContext(), message, Toast.LENGTH_SHORT).show()
    }

    override fun recenter() {
        binding.graphView.recenter()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    companion object {
        private const val ARG_LIST = "list"
        fun newInstance(list: ArrayList<PointXY>) = PointsFragment().apply {
            arguments = bundleOf(ARG_LIST to list)
        }
    }

}