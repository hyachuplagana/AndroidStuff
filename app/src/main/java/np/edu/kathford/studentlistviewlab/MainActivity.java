package np.edu.kathford.studentlistviewlab;

import android.os.Bundle;
import android.widget.ListView;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private ListView listViewStudents;
    private List<ListItem> studentList;
    private StudentListAdapter adapter;
    private StudentDetailFrag sfrag;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize ListView
        listViewStudents = findViewById(R.id.listViewContainer);

        // Create sample student data
        studentList = createSampleStudents();

        // Create and set adapter
        adapter = new StudentListAdapter(this, studentList);
        listViewStudents.setAdapter(adapter);

        // Set item click listener
        listViewStudents.setOnItemClickListener((parent, view, position, id) -> {
            // Get clicked student
            ListItem selectedStudent = studentList.get(position);

            // Create detail fragment with student data
            sfrag = new StudentDetailFrag(selectedStudent);

             FragmentManager fragmentManager = getSupportFragmentManager();
            FragmentTransaction transaction = fragmentManager.beginTransaction();
            transaction.add(android.R.id.content, sfrag , "FormFragment");
            transaction.addToBackStack(null);
            transaction.commit();
        });
    }
    @Override
    public void onBackPressed() {
        if (getSupportFragmentManager().getBackStackEntryCount() > 0) {
            getSupportFragmentManager().popBackStack();
        } else {
            super.onBackPressed();
        }
    }

    private List<ListItem> createSampleStudents() {
        List<ListItem> students = new ArrayList<>();

        students.add(new ListItem("Nikesh Sherpa", "nikesh", 101));
        students.add(new ListItem("Lilypichu", "Lily", 102));
        students.add(new ListItem("Rajesh Hamal", "Hamal", 103));
        students.add(new ListItem("Emma", "Uhmm", 104));
        students.add(new ListItem("Sykkuno", "Syk", 105));
        students.add(new ListItem("Stable Ronaldo", "Ron", 106));
        students.add(new ListItem("Lacy", "Lacy", 107));

        return students;
    }


}