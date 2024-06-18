package com.example.votesahay.ui.aboutus;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;
import android.widget.TextView;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;

import com.example.votesahay.R;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import DbObject.DmlQuery;
import MyAdapter.MySectorDetailsAdapter;
import Utility.DataBaseHelper;
import Utility.Query_Util;
import Utility.skUtil;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link fragment_aboutus#newInstance} factory method to
 * create an instance of this fragment.
 */
public class fragment_aboutus extends Fragment {

    // TODO: Rename parameter arguments, choose names that match
    // the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
    private static final String ARG_PARAM1 = "param1";
    private static final String ARG_PARAM2 = "param2";

    // TODO: Rename and change types of parameters
    private String mParam1;
    private String mParam2;

    ListView lv;

    DataBaseHelper db; // DATABAE OBJECT
    DmlQuery dml=new DmlQuery();
    Query_Util qryUtil=new Query_Util();
    skUtil util=new skUtil();





    public fragment_aboutus() {
        // Required empty public constructor
    }

    /**
     * Use this factory method to create a new instance of
     * this fragment using the provided parameters.
     *
     * @param param1 Parameter 1.
     * @param param2 Parameter 2.
     * @return A new instance of fragment fragment_sector_details.
     */
    // TODO: Rename and change types and number of parameters
    public static fragment_aboutus newInstance(String param1, String param2) {
        fragment_aboutus fragment = new fragment_aboutus();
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
        View root=inflater.inflate(R.layout.fragment_aboutus, container, false);
        TextView txt =(TextView)root.findViewById(R.id.txtAboutus) ;

        try {
           txt.setText("\"Vote Sahay\" is a newly launched Android application developed by Anvita IT Services, Adra, Purulia, in March 2024, specifically for the Lokesobha Election 2024. The application was developed in response to a requirement raised by the Mr. Deep Chatterjee WBCS(Exe),Block Dev. Officer, Puncha Development Block Purulia.\n" +
                   "The primary objective of the \"Vote Sahay\" app is to provide field-level officials who are directly involved in conducting polls with easy access to important contact numbers of key persons. This includes individuals who play crucial roles in the election process, such as election officers, polling station staff, security personnel, and other stakeholders.\n" +
                   "\n" +
                   "The application is designed to streamline the communication process by allowing users to quickly access and dial these important contacts directly from the app. This feature is especially useful in situations where immediate communication is required to address issues or resolve challenges that may arise during the election process.\n" +
                   "\n" +
                   "By providing a centralized platform for accessing key contact information, \"Vote Sahay\" aims to enhance the efficiency and effectiveness of election operations, ultimately contributing to the smooth and successful conduct of the Lokesobha Election 2024.\n");

        }
        catch(Exception err)
        {

        }
        // Inflate the layout for this fragment
        return root;
    }


}