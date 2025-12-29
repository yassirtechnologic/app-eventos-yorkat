package com.yorkkaty.eventos

import android.net.Uri
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.bumptech.glide.load.engine.DiskCacheStrategy
import com.bumptech.glide.load.resource.drawable.DrawableTransitionOptions
import com.bumptech.glide.request.RequestOptions

class GaleriaAdapter(
    private val items: MutableList<String>,
    private val onClick: (String) -> Unit,
    private val onLongClick: (Int) -> Unit
) : RecyclerView.Adapter<GaleriaAdapter.VH>() {

    inner class VH(view: View) : RecyclerView.ViewHolder(view) {
        private val img: ImageView = view.findViewById(R.id.imgItem)

        fun bind(uriStr: String) {
            try {
                if (uriStr.isNotBlank()) {
                    // ✅ Cargar tanto imágenes locales (content://) como remotas (https://)
                    Glide.with(img.context)
                        .load(Uri.parse(uriStr))
                        .apply(
                            RequestOptions()
                                .centerCrop()
                                .diskCacheStrategy(DiskCacheStrategy.ALL)
                                .placeholder(R.drawable.placeholder)
                                .error(R.drawable.error_image)
                        )
                        .transition(DrawableTransitionOptions.withCrossFade(500))
                        .into(img)
                } else {
                    img.setImageResource(R.drawable.placeholder)
                }
            } catch (e: Exception) {
                img.setImageResource(R.drawable.error_image)
            }

            // 📸 Eventos de clic corto y largo
            img.setOnClickListener { onClick(uriStr) }
            img.setOnLongClickListener {
                onLongClick(bindingAdapterPosition)
                true
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val v = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_gallery_image, parent, false)
        return VH(v)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        holder.bind(items[position])
    }

    override fun getItemCount(): Int = items.size
}

















