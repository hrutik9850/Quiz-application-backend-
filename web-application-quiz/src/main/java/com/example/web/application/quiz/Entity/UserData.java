package com.example.web.application.quiz.Entity;

import java.util.ArrayList;
import java.util.List;

import io.micrometer.common.lang.NonNull;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Entity
@Data
@Getter
@Setter
@AllArgsConstructor
@RequiredArgsConstructor
@NoArgsConstructor
@Table(name = "user_data")
public class UserData {
	 
		

		@Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    @NonNull
	    @Column(name = "full_name", length = 100)
	    private String fullName;

	    @NonNull
	    @Column(nullable = false, unique = true)
	    private String email;

	    @NonNull
	    @Column(nullable = false)
	    private String password;
	  
	    public String getDepartment() {
			return department;
		}

		public void setDepartment(String department) {
			this.department = department;
		}

		private String department;

	    private String role = "USER";
	    private int totalQuizzesTaken;
	    private int totalScore;
	    private double averageScore;

	    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
	    private List<UserQuizAttempt> quizAttempts = new ArrayList<>();

		public Long getId() {
			return id;
		}

		public void setId(Long id) {
			this.id = id;
		}

		public String getFullName() {
			return fullName;
		}

		public void setFullName(String fullName) {
			this.fullName = fullName;
		}

		public String getEmail() {
			return email;
		}

		public void setEmail(String email) {
			this.email = email;
		}

		public String getPassword() {
			return password;
		}

		public void setPassword(String password) {
			this.password = password;
		}

		public String getRole() {
			return role;
		}

		public void setRole(String role) {
			this.role = role;
		}

		public int getTotalQuizzesTaken() {
			return totalQuizzesTaken;
		}

		public void setTotalQuizzesTaken(int totalQuizzesTaken) {
			this.totalQuizzesTaken = totalQuizzesTaken;
		}

		public int getTotalScore() {
			return totalScore;
		}

		public void setTotalScore(int totalScore) {
			this.totalScore = totalScore;
		}

		public double getAverageScore() {
			return averageScore;
		}

		public void setAverageScore(double averageScore) {
			this.averageScore = averageScore;
		}

		public List<UserQuizAttempt> getQuizAttempts() {
			return quizAttempts;
		}

		public void setQuizAttempts(List<UserQuizAttempt> quizAttempts) {
			this.quizAttempts = quizAttempts;
		}
	


}
