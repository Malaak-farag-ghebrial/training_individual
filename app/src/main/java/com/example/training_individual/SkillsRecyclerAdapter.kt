package com.example.training_individual

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class SkillsRecyclerAdapter(private val skills:List<Skills>) : RecyclerView.Adapter<SkillsRecyclerAdapter.ViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int
    ): SkillsRecyclerAdapter.ViewHolder {
       val card = LayoutInflater.from(parent.context).inflate(R.layout.card_view,parent,false)
        return ViewHolder(card)
    }

    override fun onBindViewHolder(holder: SkillsRecyclerAdapter.ViewHolder, position: Int) {
        val skill = skills[position]
        skill.image?.let { holder.img.setImageResource(it) }
        holder.title.text = skill.title
        holder.subTitle.text = skill.subtitle
    }

    override fun getItemCount(): Int {
       return skills.size
    }


    class ViewHolder(view: View): RecyclerView.ViewHolder(view){
        val img = view.findViewById<ImageView>(R.id.icon)
        val title = view.findViewById<TextView>(R.id.title)
        val subTitle = view.findViewById<TextView>(R.id.subtitle)
    }

}
