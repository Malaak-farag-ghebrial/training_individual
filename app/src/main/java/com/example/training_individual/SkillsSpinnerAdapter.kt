package com.example.training_individual

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup

import android.widget.ArrayAdapter
import android.widget.ImageView
import android.widget.TextView


class SkillsSpinnerAdapter(private val context: Context,private val skills:List<Skills>)
    : ArrayAdapter<Skills>(context,0,skills) {


    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        return createView(position,convertView,parent,R.layout.card_view)
    }

    override fun getDropDownView(position: Int, convertView: View?, parent: ViewGroup): View? {
        return createView(position,convertView,parent,R.layout.card_view)
    }

    private fun createView(position:Int, convertView:View?,parent: ViewGroup,layoutId:Int): View {
        val skill = getItem(position)
        val view = convertView ?: LayoutInflater.from(context).inflate(layoutId, parent, false)
        val icon = view.findViewById<ImageView>(R.id.icon)
        val title = view.findViewById<TextView>(R.id.title)
        val subtitle = view.findViewById<TextView>(R.id.subtitle)

        skill?.image?.let { icon.setImageResource(it) }
        title.text = skill?.title
        subtitle.text = skill?.subtitle

        return view
    }

}