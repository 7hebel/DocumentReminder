package com.example.documentremidner;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;

import com.example.documentremidner.database.DokumentEntity;

import java.util.ArrayList;
import java.util.List;

public class DokumentAdapter extends BaseAdapter {

    private final MainActivity activity;
    private final List<DokumentEntity> dokumenty = new ArrayList<>();
    private final List<Integer> statusy = new ArrayList<>();

    public DokumentAdapter(MainActivity activity) {
        this.activity = activity;
    }

    public void setDokumenty(List<DokumentEntity> noweDokumenty, List<Integer> noweStatusy) {
        dokumenty.clear();
        statusy.clear();

        dokumenty.addAll(noweDokumenty);
        statusy.addAll(noweStatusy);

        notifyDataSetChanged();
    }

    @Override
    public int getCount() {
        return dokumenty.size();
    }

    @Override
    public DokumentEntity getItem(int position) {
        return dokumenty.get(position);
    }

    @Override
    public long getItemId(int position) {
        return dokumenty.get(position).id;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        return activity.komponentDokumentu(
                getItem(position),
                statusy.get(position)
        );
    }
}