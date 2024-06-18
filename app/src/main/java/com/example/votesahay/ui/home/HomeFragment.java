package com.example.votesahay.ui.home;

import android.Manifest;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import com.example.votesahay.databinding.FragmentHomeBinding;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import com.example.votesahay.R;

import MyAdapter.MyMemberListAdapter;
import MyAdapter.MySectorDetailsAdapter;
import Utility.skUtil;

public class HomeFragment extends Fragment {
    private static final int MY_PERMISSIONS_REQUEST_CALL_PHONE = 123;
    private static final int WRITE_EXTERNAL_STORAGE_PERMISSION_CODE = 1001;;
    private FragmentHomeBinding binding;
    ListView lv; // list view

    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {
        HomeViewModel homeViewModel =
                new ViewModelProvider(this).get(HomeViewModel.class);

        binding = FragmentHomeBinding.inflate(inflater, container, false);
        View root = binding.getRoot();
        lv=(ListView) root.findViewById(R.id.lstMemberdt);
        final TextView textView = binding.textHome;
        homeViewModel.getText().observe(getViewLifecycleOwner(), textView::setText);

        checkPermissionForCall();
        createOrOperDb();
        return root;
    }

    /**
     * this function will use to check permission for phone call in local device
     * Date: 30.01.2024
     * Author: bob kabi
     */

    private void checkPermissionForCall()
    {
        if (ContextCompat.checkSelfPermission(getContext(), Manifest.permission.CALL_PHONE)
                == PackageManager.PERMISSION_GRANTED) {
            // Permission is already granted; proceed with your logic
            //    makePhoneCall(phoneNumber);
        } else {
            // Request the CALL_PHONE permission
            ActivityCompat.requestPermissions(getActivity(),
                    new String[]{Manifest.permission.CALL_PHONE},
                    MY_PERMISSIONS_REQUEST_CALL_PHONE);

        }


    }

    private void createOrOperDb()
    {
        skUtil utl=new skUtil();
        try {
            if (utl.checkPermission(getActivity())) {
                // db = new DataBaseHelper(getApplicationContext());
                // utl.showMessage("Database Error","Database created successfully",getApplicationContext());
            }
            else
                utl.requestPermission(getActivity());
        }catch(Exception err)
        {
            utl.showMessage("Database Error","Database error:" + err.getMessage(),getActivity());
        }
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}