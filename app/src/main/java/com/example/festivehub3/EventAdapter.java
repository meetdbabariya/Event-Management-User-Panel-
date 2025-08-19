package com.example.festivehub3;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class EventAdapter extends RecyclerView.Adapter<EventAdapter.EventViewHolder> {
    List<EventModel> events;
    Context context;

    public EventAdapter(Context ctx, List<EventModel> events) {
        this.context = ctx;
        this.events = events;
    }

    @Override
    public EventViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        return new EventViewHolder(LayoutInflater.from(context).inflate(R.layout.item_event, parent, false));
    }

    @Override
    public void onBindViewHolder(EventViewHolder holder, int position) {
        EventModel event = events.get(position);
        holder.title.setText(event.title);
        holder.date.setText(event.date);
        holder.itemView.setOnClickListener(v -> {
            Intent i = new Intent(context, EventDetailActivity.class);
            i.putExtra("event_id", event.eventId);
            context.startActivity(i);
        });
    }

    @Override
    public int getItemCount() {
        return events.size();
    }

    class EventViewHolder extends RecyclerView.ViewHolder {
        TextView title, date;
        public EventViewHolder(View v) {
            super(v);
            title = v.findViewById(R.id.tvTitle);
            date = v.findViewById(R.id.tvDate);
        }
    }
}
