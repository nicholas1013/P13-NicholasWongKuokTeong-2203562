package my.edu.utar.passwordmanager;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.ImageView;

import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class PasswordAdapter extends RecyclerView.Adapter<PasswordAdapter.ViewHolder> {

    List<Password> list;
    AppDatabase db;
    Context context;

    public PasswordAdapter(Context context, List<Password> list, AppDatabase db) {
        this.context = context;
        this.list = list;
        this.db = db;
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.password_item, parent, false); // use our custom layout
        return new ViewHolder(v);
    }


    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {
        Password p = list.get(position);

        holder.siteName.setText(p.siteName);
        holder.username.setText("Username: " + p.username);
        // Default hidden password
        holder.password.setText("Password: ******");

        // Extra info
        holder.extraPin.setText("Extra PIN: ******");
        holder.securityQuestion.setText("Security Question: ******");
        holder.securityAnswer.setText("Answer: ******");

        // Reset all visibility states to hidden because RecyclerView reuses ViewHolders
        holder.isPasswordVisible = false;
        holder.isPinVisible = false;
        holder.isAnswerVisible = false;
        holder.isQuestionVisible = false;

        holder.eyePassword.setImageResource(R.drawable.ic_visibility_off);
        holder.eyePin.setImageResource(R.drawable.ic_visibility_off);
        holder.eyeAnswer.setImageResource(R.drawable.ic_visibility_off);
        holder.eyeQuestion.setImageResource(R.drawable.ic_visibility_off);

        // PASSWORD
        holder.eyePassword.setOnClickListener(v -> {
            if (holder.isPasswordVisible) {
                holder.password.setText("Password: ******");
                holder.eyePassword.setImageResource(R.drawable.ic_visibility_off);
                holder.isPasswordVisible = false;
            } else {
                holder.password.setText("Password: " + p.password);
                holder.eyePassword.setImageResource(R.drawable.ic_visibility);
                holder.isPasswordVisible = true;
            }
        });

        // PIN
        holder.eyePin.setOnClickListener(v -> {
            if (holder.isPinVisible) {
                holder.extraPin.setText("Extra PIN: ******");
                holder.eyePin.setImageResource(R.drawable.ic_visibility_off);
                holder.isPinVisible = false;
            } else {
                holder.extraPin.setText("Extra PIN: " + (p.extraPin != null ? p.extraPin : "-"));
                holder.eyePin.setImageResource(R.drawable.ic_visibility);
                holder.isPinVisible = true;
            }
        });

        // Security Question
        holder.eyeQuestion.setOnClickListener(v -> {
            if(holder.isQuestionVisible){
                holder.securityQuestion.setText("Security Question: ******");
                holder.eyeQuestion.setImageResource(R.drawable.ic_visibility_off);
                holder.isQuestionVisible = false;
            } else {
                holder.securityQuestion.setText("Security Question: " + (p.securityQuestion != null ? p.securityQuestion : "-"));
                holder.eyeQuestion.setImageResource(R.drawable.ic_visibility);
                holder.isQuestionVisible = true;
            }
        });

        // Security Answer
        holder.eyeAnswer.setOnClickListener(v -> {
            if (holder.isAnswerVisible) {
                holder.securityAnswer.setText("Answer: ******");
                holder.eyeAnswer.setImageResource(R.drawable.ic_visibility_off);
                holder.isAnswerVisible = false;
            } else {
                holder.securityAnswer.setText("Answer: " + (p.securityAnswer != null ? p.securityAnswer : "-"));
                holder.eyeAnswer.setImageResource(R.drawable.ic_visibility);
                holder.isAnswerVisible = true;
            }
        });


        // Click = Edit
        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(context, AddEditActivity.class);
            intent.putExtra("id", p.id);
            intent.putExtra("site", p.siteName);
            intent.putExtra("username", p.username);
            intent.putExtra("password", p.password);
            intent.putExtra("extraPin", p.extraPin);
            intent.putExtra("securityQuestion", p.securityQuestion);
            intent.putExtra("securityAnswer", p.securityAnswer);
            context.startActivity(intent);
        });

        // Long click = Delete
        holder.itemView.setOnLongClickListener(v -> {
            db.passwordDao().delete(p);
            list.remove(position);
            notifyDataSetChanged();
            Toast.makeText(context, "Password Deleted", Toast.LENGTH_SHORT).show();
            return true;
        });
    }


    @Override
    public int getItemCount() {
        return list.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView siteName, username, password, extraPin, securityQuestion, securityAnswer;

        ImageView eyePassword, eyePin, eyeAnswer, eyeQuestion;
        boolean isPasswordVisible = false;
        boolean isPinVisible = false;
        boolean isAnswerVisible = false;
        boolean isQuestionVisible = false;

        ViewHolder(View itemView) {
            super(itemView);
            siteName = itemView.findViewById(R.id.siteName);
            username = itemView.findViewById(R.id.username);
            password = itemView.findViewById(R.id.password);
            extraPin = itemView.findViewById(R.id.extraPin);
            securityQuestion = itemView.findViewById(R.id.securityQuestion);
            securityAnswer = itemView.findViewById(R.id.securityAnswer);

            eyePassword = itemView.findViewById(R.id.eyePassword);
            eyePin = itemView.findViewById(R.id.eyePin);
            eyeAnswer = itemView.findViewById(R.id.eyeAnswer);
            eyeQuestion = itemView.findViewById(R.id.eyeQuestion);
        }
    }
}
