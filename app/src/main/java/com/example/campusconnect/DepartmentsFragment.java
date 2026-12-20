
package com.example.campusconnect;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class DepartmentsFragment extends Fragment {

    private RecyclerView recyclerDepartments;
    private DepartmentAdapter adapter;
    private List<Department> departmentList;

    public DepartmentsFragment() {
        // Required empty constructor
    }

    @Nullable
    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater,
            @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(
                R.layout.fragment_departments,
                container,
                false
        );

        recyclerDepartments = view.findViewById(
                R.id.recycler_departments
        );

        recyclerDepartments.setLayoutManager(
                new LinearLayoutManager(requireContext())
        );

        loadDepartments();

        adapter = new DepartmentAdapter(
                requireContext(),
                departmentList
        );

        recyclerDepartments.setAdapter(adapter);

        return view;
    }

    private void loadDepartments() {

        departmentList = new ArrayList<>();

        String[] names = getResources().getStringArray(
                R.array.department_names
        );

        String[] hods = getResources().getStringArray(
                R.array.department_hods
        );

        String[] phones = getResources().getStringArray(
                R.array.department_phones
        );

        String[] rooms = getResources().getStringArray(
                R.array.department_rooms
        );

        String[] programmes = getResources().getStringArray(
                R.array.department_programmes
        );

        String[] descriptions = getResources().getStringArray(
                R.array.department_descriptions
        );

        String[] websites = getResources().getStringArray(
                R.array.department_websites
        );

        for (int i = 0; i < names.length; i++) {

            Department department = new Department(
                    names[i],
                    hods[i],
                    phones[i],
                    rooms[i],
                    programmes[i],
                    descriptions[i],
                    websites[i]
            );

            departmentList.add(department);
        }
    }
}
