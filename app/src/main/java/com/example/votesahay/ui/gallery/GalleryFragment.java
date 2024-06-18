package com.example.votesahay.ui.gallery;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import com.example.votesahay.R;
import com.example.votesahay.databinding.FragmentGalleryBinding;

public class GalleryFragment extends Fragment {

    private FragmentGalleryBinding binding;

    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {
        GalleryViewModel galleryViewModel =
                new ViewModelProvider(this).get(GalleryViewModel.class);

        binding = FragmentGalleryBinding.inflate(inflater, container, false);
        View root = binding.getRoot();
        TextView txt=(TextView) root.findViewById(R.id.text_gallery);
        txt.setText("\"Vote Sahay\" is a newly launched Android application developed by Anvita IT Services, Adra, Purulia, in March 2024, specifically for the Lokesobha Election 2024. The application was developed in response to a requirement raised by the Mr. Deep Chatterjee WBCS(Exe), BDO Puncha Development Block Purulia.\n" +
                "The primary objective of the \"Vote Sahay\" app is to provide field-level officials who are directly involved in conducting polls with easy access to important contact numbers of key persons. This includes individuals who play crucial roles in the election process, such as election officers, polling station staff, security personnel, and other stakeholders.\n" +
                "\n" +
                "The application is designed to streamline the communication process by allowing users to quickly access and dial these important contacts directly from the app. This feature is especially useful in situations where immediate communication is required to address issues or resolve challenges that may arise during the election process.\n" +
                "\n" +
                "By providing a centralized platform for accessing key contact information, \"Vote Sahay\" aims to enhance the efficiency and effectiveness of election operations, ultimately contributing to the smooth and successful conduct of the Lokesobha Election 2024.\n");
        final TextView textView = binding.textGallery;
        galleryViewModel.getText().observe(getViewLifecycleOwner(), textView::setText);
        return root;
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}