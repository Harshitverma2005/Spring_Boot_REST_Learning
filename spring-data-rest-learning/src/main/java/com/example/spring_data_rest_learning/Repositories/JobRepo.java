package com.example.spring_data_rest_learning.Repositories;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.spring_data_rest_learning.Model.JobPost;

@Repository
public interface  JobRepo extends JpaRepository<JobPost,Integer > {

	// List<JobPost> findByPostProfileContainingOrPostDescContaining(String postProfile, String postDesc);

    //using jpa repository and can say that we are extending the JpaRepository interface and using Hibernate also

}



