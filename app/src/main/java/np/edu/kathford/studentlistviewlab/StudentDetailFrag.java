package np.edu.kathford.studentlistviewlab;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.fragment.app.Fragment;

public class StudentDetailFrag extends Fragment {
    private ListItem student;
    public StudentDetailFrag(ListItem student) {
        this.student = student;
    }

    // IMPORTANT: Also keep empty constructor for Android system
    public StudentDetailFrag() {
        // Required empty public constructor for fragment recreation
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout
        View view = inflater.inflate(R.layout.student_fragment, container, false);

        // Check if student data exists
        if (student != null) {
            // Find TextViews
            TextView fragStudentRoll = view.findViewById(R.id.fragStudentRoll);
            TextView fragStudentName = view.findViewById(R.id.fragStudentName);
            TextView fragStudentAlias = view.findViewById(R.id.fragStudentAlias);

            // Set student data
            fragStudentRoll.setText(String.valueOf(student.getRoll()));
            fragStudentName.setText(student.getName());
            fragStudentAlias.setText(student.getAlias());
        }

        return view;
    }
}
