package com.example.votesahay.ui.pollingstation;

import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;

import com.example.votesahay.R;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import DbObject.DmlQuery;
import MyAdapter.MyPollingStationDetailsAdapter;
import MyAdapter.MySectorDetailsAdapter;
import Utility.DataBaseHelper;
import Utility.QueryUtil;
import Utility.Query_Util;
import Utility.skUtil;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link fragment_polling_details#newInstance} factory method to
 * create an instance of this fragment.
 */
public class fragment_polling_details extends Fragment {

    // TODO: Rename parameter arguments, choose names that match
    // the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
    private static final String ARG_PARAM1 = "param1";
    private static final String ARG_PARAM2 = "param2";
    private final int iConst_Arr_BLO_MOB=0;
    private final int iConst_Arr_SO_MOB=1;
    private final int iConst_Arr_AST_SO_MOB=2;
    private final int iConst_Arr_SO_POLICE_MOB=3;
    private final int iConst_Arr_OC_POLICE_MOB=4;
    private final int iConst_Arr_JT_BDO_MOB=5;
    private final int iConst_Arr_OC_ELECTION_MOB=6;
    private final int iConst_Arr_OC_VEHICLE_MOB=7;
    private final int iConst_Arr_OC_EVM_MOB=8;
    private final int iConst_Arr_BDO_MOB=9;
    private final int iConst_Arr_SDO_MANBAZAR_MOB=10;
    private final int iConst_Arr_KEY_HOLDER_MOB=11;
    private final int iConst_Arr_W_CAREER_MOB=12;
    private final int iConst_Arr_SHADOW_ZONE_Y_N=13;
    private final int iConst_Arr_DC_RC_Distance_KM=14;
    private final int iConst_Arr_BHQ_DISTANCE=15;
    private final int iConst_Arr_GP_Distance_KM=16;
    private final int iConst_Arr_PC_NO=17;
    private final int iConst_Arr_AC_NO=18;
    private final int iConst_Arr_SEC_NO=19;
    private final int iConst_Arr_PS_NO=20;
    private final int iConst_Arr_PS_NAME=21;
    private final int iConst_Arr_SO_NAME=22;
    private final int iConst_Arr_BLO_NAME=23;
    private final int iConst_Arr_PS_ADDRESS=24;
    private final int iConst_Arr_District_DISTRICT=25;
    private final int iConst_Arr_SUB_DIVISION=26;
    private final int iConst_Arr_Block_BLOCK=27;
    private final int iConst_Arr_PC_NAME=28;
    private final int iConst_Arr_AC_NAME=29;
    private final int iConst_Arr_SECTOR_NAME=30;


    // TODO: Rename and change types of parameters
    private String mParam1="0"; // parameter as sector no
    private String mParam2;
    ListView lv;
    Button btnSearchPollingSt;
    TextView txtSearchPSno;
    skUtil util=new skUtil();
    DataBaseHelper db; // DATABAE OBJECT
    DmlQuery dml=new DmlQuery();
    Query_Util qryUtil=new Query_Util();
    public fragment_polling_details() {
        // Required empty public constructor
    }

    /**
     * Use this factory method to create a new instance of
     * this fragment using the provided parameters.
     *
     * @param param1 Parameter 1.
     * @param param2 Parameter 2.
     * @return A new instance of fragment fragment_polling_details.
     */
    // TODO: Rename and change types and number of parameters
    public static fragment_polling_details newInstance(String param1, String param2) {
        fragment_polling_details fragment = new fragment_polling_details();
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

        View root=inflater.inflate(R.layout.fragment_polling_details, container, false);
        lv=(ListView)root.findViewById(R.id.lstPollingStationDetails) ;
        btnSearchPollingSt=(Button)root.findViewById(R.id.btnSearchPollingSt);
        txtSearchPSno=(TextView)root.findViewById(R.id.txtSearchPollingStation);
        try {
            if(util.checkPermission(container.getContext()))
                db = new DataBaseHelper(getContext());
            else
                util.requestPermission(getActivity());
            displayMemberList();
            AddListner();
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
     * This function is used to add all type of listner used in this module
     *
     */
    private void AddListner()
    {
        btnSearchPollingSt.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
               SearchPollingStation( txtSearchPSno.getText().toString().trim());
            }
        });
    }


    /**
     * this function is used to search a particluer PS No within the list
     * to make easier
     * Date: 07.02.2024
     * Author: Bob kabi
     */
    private void SearchPollingStation(String SearchPSNO) {
        View v1;
        TextView txtpsno;
        //int position=0,totalQuantity;
        skUtil dt = new skUtil();
        for (int i = 0; i < lv.getCount(); i++) {
            lv.setSelection(i);
            v1 = util.getViewByPosition(i, lv);
            txtpsno = (TextView) v1.findViewById(R.id.txtPSno);

            if(SearchPSNO.compareToIgnoreCase(txtpsno.getText().toString())==0)
            {
                lv.setSelection(i);
                lv.setFocusable(true);
               // edtTempPara.requestFocus();
                return;
            }
        }
        util.showMessage("Search Message","Record not found",getContext());
    }


    /**
     * this function is used to display the list of sector
     * Date: 07.02.2024
     * Author: Bob kabi
     */
    private void displayMemberList() throws Exception
    {
        String Const_Rpl_Condition="where FK$3=[sectorno]";
        List<Map<String, String>> dataList = new ArrayList<>();
        FragmentManager fragmentManager =  requireActivity().getSupportFragmentManager();   // used to display the child fragment
        db = new DataBaseHelper(getContext());
        db.opendatabase();
        String qry=dml.DML_GET_POLLING_STATION_DETAILS;

        if(mParam1.compareToIgnoreCase("0")==0){
            qry=qry.replace("[WHERECOND]","");
        }
        else
        {
            qry=qry.replace("[WHERECOND]",Const_Rpl_Condition);
            qry=qry.replace("[sectorno]",mParam1);
        }
        String QryResult[][]=qryUtil.getRecordSet2D(qry,db.myDb);
        String ColName[]=qryUtil.getColumnNames();
        db.close();

        // fetch and display the query result i.e. PS details
        for (int i = 0; i < QryResult.length; i++) {
            Map<String, String> dataItem = new HashMap<>();
            dataItem.put(ColName[iConst_Arr_BLO_MOB],  QryResult[i][iConst_Arr_BLO_MOB]);
            dataItem.put(ColName[iConst_Arr_SO_MOB],  QryResult[i][iConst_Arr_SO_MOB]);
            dataItem.put(ColName[iConst_Arr_AST_SO_MOB],  QryResult[i][iConst_Arr_AST_SO_MOB]);
            dataItem.put(ColName[iConst_Arr_SO_POLICE_MOB],  QryResult[i][iConst_Arr_SO_POLICE_MOB]);
            dataItem.put(ColName[iConst_Arr_OC_POLICE_MOB],  QryResult[i][iConst_Arr_OC_POLICE_MOB]);
            dataItem.put(ColName[iConst_Arr_JT_BDO_MOB],  QryResult[i][iConst_Arr_JT_BDO_MOB]);
            dataItem.put(ColName[iConst_Arr_OC_ELECTION_MOB],  QryResult[i][iConst_Arr_OC_ELECTION_MOB]);
            dataItem.put(ColName[iConst_Arr_OC_VEHICLE_MOB],  QryResult[i][iConst_Arr_OC_VEHICLE_MOB]);
            dataItem.put(ColName[iConst_Arr_OC_EVM_MOB],  QryResult[i][iConst_Arr_OC_EVM_MOB]);
            dataItem.put(ColName[iConst_Arr_BDO_MOB],  QryResult[i][iConst_Arr_BDO_MOB]);
            dataItem.put(ColName[iConst_Arr_SDO_MANBAZAR_MOB],  QryResult[i][iConst_Arr_SDO_MANBAZAR_MOB]);
            dataItem.put(ColName[iConst_Arr_KEY_HOLDER_MOB],  QryResult[i][iConst_Arr_KEY_HOLDER_MOB]);
            dataItem.put(ColName[iConst_Arr_W_CAREER_MOB],  QryResult[i][iConst_Arr_W_CAREER_MOB]);
            dataItem.put(ColName[iConst_Arr_SHADOW_ZONE_Y_N],  QryResult[i][iConst_Arr_SHADOW_ZONE_Y_N]);
            dataItem.put(ColName[iConst_Arr_DC_RC_Distance_KM],  QryResult[i][iConst_Arr_DC_RC_Distance_KM]);
            dataItem.put(ColName[iConst_Arr_BHQ_DISTANCE],  QryResult[i][iConst_Arr_BHQ_DISTANCE]);
            dataItem.put(ColName[iConst_Arr_GP_Distance_KM],  QryResult[i][iConst_Arr_GP_Distance_KM]);
            dataItem.put(ColName[iConst_Arr_PC_NO],  QryResult[i][iConst_Arr_PC_NO]);
            dataItem.put(ColName[iConst_Arr_AC_NO],  QryResult[i][iConst_Arr_AC_NO]);
            dataItem.put(ColName[iConst_Arr_SEC_NO],  QryResult[i][iConst_Arr_SEC_NO]);
            dataItem.put(ColName[iConst_Arr_PS_NO],  QryResult[i][iConst_Arr_PS_NO]);
            dataItem.put(ColName[iConst_Arr_PS_NAME],  QryResult[i][iConst_Arr_PS_NAME]);
            dataItem.put(ColName[iConst_Arr_SO_NAME],  QryResult[i][iConst_Arr_SO_NAME]);
            dataItem.put(ColName[iConst_Arr_BLO_NAME],  QryResult[i][iConst_Arr_BLO_NAME]);
            dataItem.put(ColName[iConst_Arr_PS_ADDRESS],  QryResult[i][iConst_Arr_PS_ADDRESS]);
            dataItem.put(ColName[iConst_Arr_District_DISTRICT],  QryResult[i][iConst_Arr_District_DISTRICT]);
            dataItem.put(ColName[iConst_Arr_SUB_DIVISION],  QryResult[i][iConst_Arr_SUB_DIVISION]);
            dataItem.put(ColName[iConst_Arr_Block_BLOCK],  QryResult[i][iConst_Arr_Block_BLOCK]);
            dataItem.put(ColName[iConst_Arr_PC_NAME],  QryResult[i][iConst_Arr_PC_NAME]);
            dataItem.put(ColName[iConst_Arr_AC_NAME],  QryResult[i][iConst_Arr_AC_NAME]);
            dataItem.put(ColName[iConst_Arr_SECTOR_NAME],  QryResult[i][iConst_Arr_SECTOR_NAME]);
            dataList.add(dataItem);
        }
        // Specify the keys used in the layout and the corresponding views to bind
        String[] from = {"Name", "Designation", "ContactNo"};
        int[] to = {R.id.txtSectorname, R.id.txtSectorno, R.id.txtSectorofficername};

        // Create the custom adapter
        MyPollingStationDetailsAdapter adapter = new MyPollingStationDetailsAdapter(
                getContext(),
                dataList,
                R.layout.mylist_cardview_polingstationdetails,
                from,
                to,
                fragmentManager
        );

        // Find the ListView in your layout

        // Set the adapter for the ListView
        lv.setAdapter(adapter);
    }

}