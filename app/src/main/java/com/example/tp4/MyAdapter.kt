package com.example.tp4

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.ImageView
import android.widget.TextView

class MyAdapter(context: Context, fruit: List<Fruit>): ArrayAdapter<Fruit>(context, 0, fruit) {
    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val f = getItem(position)
        val view = convertView?: LayoutInflater.from(context).inflate(R.layout.fruit_item, parent, false)
        val fruitImage = view.findViewById<ImageView>(R.id.Fimg)
        val fruitName = view.findViewById<TextView>(R.id.fNom)
        val fruitDesc = view.findViewById<TextView>(R.id.fCl)

        f.let {
            fruitImage.setImageResource(it!!.img)
            fruitName.text = it.name
            fruitDesc.text = it.calories.toString()
            }
        return view
    }
}