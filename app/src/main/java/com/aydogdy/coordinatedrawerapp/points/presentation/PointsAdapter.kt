package com.aydogdy.coordinatedrawerapp.points.presentation

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.aydogdy.coordinatedrawerapp.common.domain.model.PointXY
import com.aydogdy.coordinatedrawerapp.databinding.TableItemBinding
import com.aydogdy.coordinatedrawerapp.points.presentation.PointsAdapter.VH

class PointsAdapter : ListAdapter<PointXY, VH>(DIFF) {

    override fun onCreateViewHolder(p: ViewGroup, vt: Int) = VH(
        TableItemBinding.inflate(LayoutInflater.from(p.context), p, false)
    )

    override fun onBindViewHolder(h: VH, i: Int) = h.bind(getItem(i))

    class VH(private val binding: TableItemBinding) : RecyclerView.ViewHolder(binding.root) {
        private val t1 = binding.tvX
        private val t2 = binding.tvY
        fun bind(p: PointXY) { t1.text = "x = ${p.x}"; t2.text = "y = ${p.y}" }
    }

    companion object {
        private val DIFF = object : DiffUtil.ItemCallback<PointXY>() {
            override fun areItemsTheSame(o: PointXY, n: PointXY) = o === n
            override fun areContentsTheSame(o: PointXY, n: PointXY) = o == n
        }
    }
}