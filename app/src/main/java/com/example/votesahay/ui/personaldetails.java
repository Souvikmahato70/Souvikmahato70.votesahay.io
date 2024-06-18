package com.example.votesahay.ui;

import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;

import com.example.votesahay.R;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import MyAdapter.myPersonalDetailsAdapter;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link personaldetails#newInstance} factory method to
 * create an instance of this fragment.
 */
public class personaldetails extends Fragment {

    // TODO: Rename parameter arguments, choose names that match
    // the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
    private static final String ARG_PARAM1 = "param1";
    private static final String ARG_PARAM2 = "param2";

    // TODO: Rename and change types of parameters
    private String mParam1;
    private String mParam2;



    ListView lv;



    public personaldetails() {
        // Required empty public constructor
    }

    /**
     * Use this factory method to create a new instance of
     * this fragment using the provided parameters.
     *
     * @param param1 Parameter 1.
     * @param param2 Parameter 2.
     * @return A new instance of fragment personaldetails.
     */
    // TODO: Rename and change types and number of parameters
    public static personaldetails newInstance(String param1, String param2) {
        personaldetails fragment = new personaldetails();
        Bundle args = new Bundle();
        args.putString(ARG_PARAM1, param1);
        args.putString(ARG_PARAM2, param2);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            mParam1 = getArguments().getString(ARG_PARAM1);
            mParam2 = getArguments().getString(ARG_PARAM2);
        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View root = inflater.inflate(R.layout.fragment_personaldetails, container, false);
        displayMemberList();
        lv = (ListView) root.findViewById(R.id.lstdetail);
        return root;

    }
    /**
     * this function is used to display the list of sector
     * Date: 07.02.2024
     * Author: Bob kabi
     */
    private void displayMemberList()  {
        List<Map<String, String>> dataList = new ArrayList<>();
        FragmentManager fragmentManager = requireActivity().getSupportFragmentManager();

        for (int i = 1; i <= 5; i++) {
            Map<String, String> dataItem = new HashMap<>();
            dataItem.put("Name","Person " + i);
            dataItem.put("Address", "purulia " + i);
            dataItem.put("ContactNo", "8972559050");
            dataList.add(dataItem);
            // Specify the keys used in the layout and the corresponding views to bind
         //   String[] from = {"Name",  "Address", "ContactNo"};
         //   int[] to = {R.id.txtNamePrsnl,  R.id.txtAddress,R.id.txtContactno1};

            // Create the custom adapter
            myPersonalDetailsAdapter adapter = new myPersonalDetailsAdapter(
                    getContext(),
                    dataList,
                    R.layout.mylist_cardview_personaldetails,
                    from,
                    to,
                    fragmentManager
            );

            // Find the ListView in your layout

            // Set the adapter for the ListView
            lv.setAdapter(adapter);
        }
    }
}
