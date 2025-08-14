package com.aydogdy.coordinatedrawerapp.main.presentation


import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import com.aydogdy.coordinatedrawerapp.App
import com.aydogdy.coordinatedrawerapp.common.domain.model.PointXY
import com.aydogdy.coordinatedrawerapp.databinding.FragmentMainBinding
import moxy.MvpAppCompatFragment
import moxy.ktx.moxyPresenter
import javax.inject.Inject
import javax.inject.Provider

class MainFragment: MvpAppCompatFragment(), MainView {

    private var _binding: FragmentMainBinding? = null
    private val binding get() = _binding!!

    @Inject
    lateinit var presenterProvider: Provider<MainPresenter>
    private val presenter by moxyPresenter { presenterProvider.get() }


    override fun onCreate(savedInstanceState: Bundle?) {
        App.appComponent.inject(this)
        super.onCreate(savedInstanceState)
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentMainBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.btnGo.setOnClickListener {
            presenter.onGoClicked(binding.etCount.text.toString())
        }
    }

    override fun showLoading(show: Boolean) { binding.btnGo.isEnabled = !show }

    override fun showError(message: String) { Toast.makeText(requireContext(), message, Toast.LENGTH_SHORT).show() }

    override fun openPoints(list: ArrayList<PointXY>) { presenter.toList(list) }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}