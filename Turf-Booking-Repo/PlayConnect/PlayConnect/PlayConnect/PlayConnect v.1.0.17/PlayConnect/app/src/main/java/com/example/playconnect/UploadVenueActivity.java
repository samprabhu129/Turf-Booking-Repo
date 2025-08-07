package com.example.playconnect;

import android.Manifest;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.FirebaseApp;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.storage.FirebaseStorage;
import com.google.firebase.storage.StorageReference;
import com.google.firebase.storage.UploadTask;
import com.karumi.dexter.Dexter;
import com.karumi.dexter.PermissionToken;
import com.karumi.dexter.listener.PermissionDeniedResponse;
import com.karumi.dexter.listener.PermissionGrantedResponse;
import com.karumi.dexter.listener.PermissionRequest;
import com.karumi.dexter.listener.single.PermissionListener;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import dalvik.system.DexClassLoader;

public class UploadVenueActivity extends AppCompatActivity
{
    TextView VenueName, VenueAddress, VenueDescription, VenuePrice;
    ImageView UploadImage, VenueImage;
    Button Submit;
    Uri ImageUri;
    RelativeLayout relativeLayout;
    private FirebaseDatabase database;
    private FirebaseStorage firebaseStorage;
    ProgressDialog dialog;

    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_upload_venue);

        database = FirebaseDatabase.getInstance();
        firebaseStorage = FirebaseStorage.getInstance();
        dialog = new ProgressDialog(this);
        dialog.setProgressStyle(ProgressDialog.STYLE_SPINNER);
        dialog.setMessage("Please Wait..");
        dialog.setCancelable(false);
        dialog.setTitle("Venue Uploading");
        dialog.setCanceledOnTouchOutside(false);

        VenueName = findViewById(R.id.venuename);
        VenueAddress = findViewById(R.id.venueaddress);
        VenueDescription = findViewById(R.id.venuedescription);
        VenuePrice = findViewById(R.id.venueprice);

        UploadImage = findViewById(R.id.uploadbtn);
        VenueImage = findViewById(R.id.venueImage);

        Submit = findViewById(R.id.submit);

        relativeLayout = findViewById(R.id.relative);

        UploadImage.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                UploadImage();
                relativeLayout.setVisibility(View.VISIBLE);
                UploadImage.setVisibility(View.GONE);
            }
        });

        Submit.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                dialog.show();

                if (ImageUri != null)
                {
                    final StorageReference reference = firebaseStorage.getReference().child("Venue")
                            .child(System.currentTimeMillis() + "");

                    reference.putFile(ImageUri).addOnSuccessListener(new OnSuccessListener<UploadTask.TaskSnapshot>()
                    {
                        @Override
                        public void onSuccess(UploadTask.TaskSnapshot taskSnapshot)
                        {
                            reference.getDownloadUrl().addOnSuccessListener(new OnSuccessListener<Uri>()
                            {
                                @Override
                                public void onSuccess(Uri uri)
                                {
                                    VenueModel model = new VenueModel();
                                    model.setVenueImage(uri.toString());

                                    model.setVenueName(VenueName.getText().toString());
                                    model.setVenueDescription(VenueDescription.getText().toString());
                                    model.setVenueAddress(VenueAddress.getText().toString());
                                    model.setVenuePrice(VenuePrice.getText().toString());

                                    database.getReference().child("venue").push().setValue(model)
                                            .addOnSuccessListener(new OnSuccessListener<Void>()
                                            {
                                                @Override
                                                public void onSuccess(Void unused)
                                                {
                                                    Toast.makeText(UploadVenueActivity.this, "Venue Added", Toast.LENGTH_SHORT).show();
                                                    dialog.dismiss();
                                                }
                                            })
                                            .addOnFailureListener(new OnFailureListener()
                                            {
                                                @Override
                                                public void onFailure(@NonNull Exception e)
                                                {
                                                    dialog.dismiss();
                                                    Log.e("UploadVenueActivity","Error Uploading Venue",e);
                                                    Toast.makeText(UploadVenueActivity.this, "Error", Toast.LENGTH_SHORT).show();
                                                }
                                            });
                                }
                            });
                        }
                    });
                }
                else
                {
                    Toast.makeText(UploadVenueActivity.this, "Please select an image", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
    private void UploadImage()
    {

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R)
        {
            Dexter.withContext(this)
                    .withPermission(Manifest.permission.READ_MEDIA_IMAGES)
                    .withListener(new PermissionListener()
                    {
                        @Override
                        public void onPermissionGranted(PermissionGrantedResponse permissionGrantedResponse)
                        {
                            Intent intent = new Intent();
                            intent.setType("image/*");
                            intent.setAction(Intent.ACTION_GET_CONTENT);
                            startActivityForResult(intent, 101);
                        }

                        @Override
                        public void onPermissionDenied(PermissionDeniedResponse permissionDeniedResponse)
                        {
                            Toast.makeText(UploadVenueActivity.this, "Permission Denied", Toast.LENGTH_SHORT).show();
                        }

                        @Override
                        public void onPermissionRationaleShouldBeShown(PermissionRequest permissionRequest, PermissionToken permissionToken)
                        {
                            permissionToken.continuePermissionRequest();
                        }
                    }).check();
        }

        else
        {
            Dexter.withContext(this)
                    .withPermission(Manifest.permission.READ_EXTERNAL_STORAGE)
                    .withListener(new PermissionListener()
                    {
                        @Override
                        public void onPermissionGranted(PermissionGrantedResponse permissionGrantedResponse)
                        {
                            Intent intent = new Intent();
                            intent.setType("image/*");
                            intent.setAction(Intent.ACTION_GET_CONTENT);
                            startActivityForResult(intent, 101);
                        }

                        @Override
                        public void onPermissionDenied(PermissionDeniedResponse permissionDeniedResponse)
                        {
                            Toast.makeText(UploadVenueActivity.this, "Permission Denied", Toast.LENGTH_SHORT).show();

                        }

                        @Override
                        public void onPermissionRationaleShouldBeShown(PermissionRequest permissionRequest, PermissionToken permissionToken)
                        {
                            permissionToken.continuePermissionRequest();
                        }
                    }).check();
        }
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data)
    {
        super.onActivityResult(requestCode, resultCode, data);
        if(requestCode == 101 && resultCode ==RESULT_OK){
            ImageUri = data.getData();

            VenueImage.setImageURI(ImageUri);
        }
    }
}

