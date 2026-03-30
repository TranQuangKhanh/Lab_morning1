package com.example.labonclass;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import java.util.List;

public class UserAdapter extends BaseAdapter {
    private Context context;
    private List<User> userList;

    public UserAdapter(Context context, List<User> userList) {
        this.context = context;
        this.userList = userList;
    }

    // Lớp nội bộ để giữ các View (Đây chính là ViewHolder)
    private static class ViewHolder {
        TextView txtName;
        TextView txtLocation;
    }

    @Override
    public int getCount() { return userList.size(); }

    @Override
    public Object getItem(int i) { return userList.get(i); }

    @Override
    public long getItemId(int i) { return i; }

    @Override
    public View getView(int i, View view, ViewGroup viewGroup) {
        ViewHolder holder;

        if (view == null) {
            // 1. Nếu dòng chưa tồn tại, tạo mới và ánh xạ View
            view = LayoutInflater.from(context).inflate(R.layout.item_user, viewGroup, false);
            holder = new ViewHolder();
            holder.txtName = view.findViewById(R.id.txtName);
            holder.txtLocation = view.findViewById(R.id.txtLocation);

            // 2. Lưu holder vào tag của view để tái sử dụng
            view.setTag(holder);
        } else {
            // 3. Nếu dòng đã có, chỉ cần lấy holder ra, không cần findViewById nữa
            holder = (ViewHolder) view.getTag();
        }

        // 4. Đổ dữ liệu vào
        User user = userList.get(i);
        holder.txtName.setText(user.getName());
        holder.txtLocation.setText(user.getLocation());

        return view;
    }
}