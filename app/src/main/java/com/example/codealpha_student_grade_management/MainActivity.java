package com.example.codealpha_student_grade_management;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    EditText etName, etGrade;
    Button btnAdd, btnReport;
    TextView tvReport;

    ArrayList<Student> students = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etName = findViewById(R.id.etName);
        etGrade = findViewById(R.id.etGrade);

        btnAdd = findViewById(R.id.btnAdd);
        btnReport = findViewById(R.id.btnReport);

        tvReport = findViewById(R.id.tvReport);

        btnAdd.setOnClickListener(v -> {

            String name = etName.getText().toString().trim();
            String gradeText = etGrade.getText().toString().trim();

            if (name.isEmpty()) {
                tvReport.setText("Please enter student name");
                return;
            }

            if (gradeText.isEmpty()) {
                tvReport.setText("Please enter grade");
                return;
            }

            try {
                double grade = Double.parseDouble(gradeText);

                students.add(new Student(name, grade));

                etName.setText("");
                etGrade.setText("");

                tvReport.setText("Student Added Successfully!");

            } catch (NumberFormatException e) {
                tvReport.setText("Please enter a valid grade");
            }
        });

        btnReport.setOnClickListener(v -> {

            if(students.isEmpty()){
                tvReport.setText("No Students Available");
                return;
            }

            double total = 0;
            double highest = students.get(0).getGrade();
            double lowest = students.get(0).getGrade();

            StringBuilder report = new StringBuilder();

            for(Student s : students){

                report.append("Name: ")
                        .append(s.getName())
                        .append(" Grade: ")
                        .append(s.getGrade())
                        .append("\n");

                total += s.getGrade();

                if(s.getGrade() > highest)
                    highest = s.getGrade();

                if(s.getGrade() < lowest)
                    lowest = s.getGrade();
            }

            double average = total / students.size();

            report.append("\n\nAverage: ")
                    .append(average);

            report.append("\nHighest: ")
                    .append(highest);

            report.append("\nLowest: ")
                    .append(lowest);

            tvReport.setText(report.toString());
        });
    }
}
