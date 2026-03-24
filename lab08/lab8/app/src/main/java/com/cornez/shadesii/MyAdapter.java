package com.cornez.shadesii;

import android.app.Activity;
import android.content.Intent;
import android.support.annotation.NonNull;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import android.app.Fragment;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class MyAdapter extends RecyclerView.Adapter<MyAdapter.ViewHolder>{
    private List<String> mData;
    public static String information;
    List<String> shadelisting;
    List<String> shadeNameDetail;
    MyAdapter(List<String> data) {
        mData = data;
    }

    // 建立ViewHolder
    class ViewHolder extends RecyclerView.ViewHolder{
        // 宣告元件
        private TextView list_item_shade_textview;

        ViewHolder(View itemView) {
            super(itemView);
            shadelisting = new ArrayList<String>(Arrays.asList(DummyData.shade_name));
            shadeNameDetail = new ArrayList<String>(Arrays.asList(DummyData.shade_detail));
            list_item_shade_textview = (TextView) itemView.findViewById(R.id.list_item_shade_textview);
            itemView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    int i=getAdapterPosition();
                    String shadeIndexString = shadelisting.get(i);
                    information = shadeIndexString + "\n\n\n" + shadeNameDetail.get(i);
                    MyListFragment.listener.onColorItemSelected(information);
                }
            });
        }
    }


    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        // 連結項目布局檔list_item
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.list_item_shade, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {
        // 設置txtItem要顯示的內容
        holder.list_item_shade_textview.setText(mData.get(position));
    }

    @Override
    public int getItemCount() {
        return mData.size();
    }

}
