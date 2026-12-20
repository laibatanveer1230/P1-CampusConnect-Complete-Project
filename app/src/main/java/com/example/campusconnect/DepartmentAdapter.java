
package com.example.campusconnect;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class DepartmentAdapter extends RecyclerView.Adapter<DepartmentAdapter.DepartmentViewHolder> {

    private final Context context;
    private final List<Department> departmentList;

    public DepartmentAdapter(Context context, List<Department> departmentList) {
        this.context = context;
        this.departmentList = departmentList;
    }

    @NonNull
    @Override
    public DepartmentViewHolder onCreateViewHolder(
            @NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(context)
                .inflate(R.layout.item_department, parent, false);

        return new DepartmentViewHolder(view);
    }

    @Override
    public void onBindViewHolder(
            @NonNull DepartmentViewHolder holder, int position) {

        Department department = departmentList.get(position);

        holder.departmentName.setText(department.getName());
        holder.departmentHod.setText(
                context.getString(R.string.department_hod)
                        + ": " + department.getHod()
        );

        holder.itemView.setOnClickListener(v -> {

            Intent intent = new Intent(
                    context,
                    DepartmentDetailActivity.class
            );

            intent.putExtra("name", department.getName());
            intent.putExtra("hod", department.getHod());
            intent.putExtra("phone", department.getPhone());
            intent.putExtra("room", department.getRoom());
            intent.putExtra("programmes", department.getProgrammes());
            intent.putExtra("description", department.getDescription());
            intent.putExtra("website", department.getWebsite());

            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return departmentList.size();
    }

    public static class DepartmentViewHolder
            extends RecyclerView.ViewHolder {

        TextView departmentName;
        TextView departmentHod;

        public DepartmentViewHolder(@NonNull View itemView) {
            super(itemView);

            departmentName = itemView.findViewById(
                    R.id.txt_department_name
            );

            departmentHod = itemView.findViewById(
                    R.id.txt_department_hod
            );
        }
    }
}
