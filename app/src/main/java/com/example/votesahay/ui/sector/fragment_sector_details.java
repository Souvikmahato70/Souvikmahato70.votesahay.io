package com.example.votesahay.ui.sector;

import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ExpandableListAdapter;
import android.widget.ListView;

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
 * Use the {@link fragment_sector_details#newInstance} factory method to
 * create an instance of this fragment.
 */
public class fragment_sector_details extends Fragment {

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


    private final int iConst_Arr_SO_MOB=0;
    private final int iConst_Arr_AST_SO_MOB=1;
    private final int iConst_Arr_SO_POLICE_MOB=2;
    private final int iConst_Arr_SEC_NO=3;
    private final int iConst_Arr_SO_NAME=4;
    private final int iConst_Arr_SECTOR_NAME=5;
    private final int iConst_Arr_No_Of_PS=6;



    public fragment_sector_details() {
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
    public static fragment_sector_details newInstance(String param1, String param2) {
        fragment_sector_details fragment = new fragment_sector_details();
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
        View root=inflater.inflate(R.layout.fragment_sector_details, container, false);
        lv=(ListView)root.findViewById(R.id.lstSectordetails) ;

        try {
            if(util.checkPermission(container.getContext()))
                db = new DataBaseHelper(getContext());
            else
                util.requestPermission(getActivity());
            displayMemberList();
        }
        catch(Exception err)
        {
            if(err.getMessage().contains("not readable"))
                util.showMessage("Database error","Please delete your old folder named DBVSDB from your download folder and reopen your application" ,getContext());
            else
                util.showMessage("Database error","Error:" + err.getMessage(),getContext());
        }
        // Inflate the layout for this fragment
        return root;
    }

    /**
     * this function is used to display the list of sector
     * Date: 07.02.2024
     * Author: Bob kabi
     */
    private void displayMemberList() throws Exception
    {
        List<Map<String, String>> dataList = new ArrayList<>();
        FragmentManager fragmentManager =  requireActivity().getSupportFragmentManager();

        db = new DataBaseHelper(getContext());
        db.opendatabase();
        String qry=dml.DML_GET_SECTOR_DATEILS;
        String QryResult[][]=qryUtil.getRecordSet2D(qry,db.myDb);
        String ColName[]=qryUtil.getColumnNames();
        db.close();
        // Populate the data list with sample data
        for (int i = 0; i < QryResult.length; i++) {
            Map<String, String> dataItem = new HashMap<>();
            dataItem.put(ColName[iConst_Arr_SO_NAME],  QryResult[i][iConst_Arr_SO_NAME]);
            dataItem.put(ColName[iConst_Arr_SEC_NO],  QryResult[i][iConst_Arr_SEC_NO]);
            dataItem.put(ColName[iConst_Arr_SO_MOB],  QryResult[i][iConst_Arr_SO_MOB]);
            dataItem.put(ColName[iConst_Arr_AST_SO_MOB],  QryResult[i][iConst_Arr_AST_SO_MOB]);
            dataItem.put(ColName[iConst_Arr_SO_POLICE_MOB],  QryResult[i][iConst_Arr_SO_POLICE_MOB]);
            dataItem.put(ColName[iConst_Arr_No_Of_PS],  QryResult[i][iConst_Arr_No_Of_PS]);
            dataList.add(dataItem);
        }
        // Specify the keys used in the layout and the corresponding views to bind
        String[] from = {"Name", "Designation", "ContactNo"};
        int[] to = {R.id.txtSectorname, R.id.txtSectorno, R.id.txtSectorofficername};

        // Create the custom adapter
        MySectorDetailsAdapter adapter = new MySectorDetailsAdapter(
                getContext(),
                dataList,
                R.layout.mylist_cardview_sectordetails,
                from,
                to,
                fragmentManager
        );

        // Find the ListView in your layout

        // Set the adapter for the ListView
        lv.setAdapter(adapter);
    }

}