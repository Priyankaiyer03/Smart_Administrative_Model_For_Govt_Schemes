package com.govtschemes.junit.controller;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.when;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import com.govtschemes.controller.QueryController;
import com.govtschemes.entity.Member;
import com.govtschemes.entity.Query;
import com.govtschemes.entity.Scheme;
import com.govtschemes.service.QueryService;

public class QueryControllerTest {

    @Mock
    private QueryService queryService;

    @InjectMocks
    private QueryController queryController;

    private Query query;
    private Member member;
    private Scheme scheme;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);

        query = new Query();
        query.setId(1L);
        query.setMessage("test message");
        query.setReply("test reply");

        member = new Member();
        member.setId(1L);

        scheme = new Scheme();
        scheme.setId((int) 1L);
    }

    @Test
    public void testRetrieveAllQueries() {
        List<Query> queryList = new ArrayList<>();
        queryList.add(query);

        when(queryService.getAllQueries()).thenReturn(queryList);

        ResponseEntity<?> response = queryController.retrieveAllQueries();

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).isEqualTo(queryList);
    }

    @Test
    public void testRetrieveAllQueriesByMember() {
        List<Query> queryList = new ArrayList<>();
        queryList.add(query);

        when(queryService.getAllQueriesByMember(anyLong())).thenReturn(queryList);

        ResponseEntity<?> response = queryController.retrieveAllQueriesByMember(1L);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).isEqualTo(queryList);
    }

    @Test
    public void testRetrieveSingleQuery() {
        when(queryService.getSingleQuery(anyLong())).thenReturn(query);

        ResponseEntity<?> response = queryController.retrieveSingleQuery(1L);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).isEqualTo(query);
    }

    @Test
    public void testCreateTheQuery() {
        when(queryService.createQuery(anyLong(), any(Integer.class), any(Query.class))).thenReturn(query);

        ResponseEntity<?> response = queryController.createTheQuery(query, 1L, 1);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.CREATED);
        assertThat(response.getBody()).isEqualTo(query);
    }

    @Test
    public void testUpdateTheQuery() {
        when(queryService.updateQuery(anyLong(), any(Query.class))).thenReturn(query);

        ResponseEntity<?> response = queryController.updateTheQuery(query, 1L);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.CREATED);
        assertThat(response.getBody()).isEqualTo(query);
    }

    @Test
    public void testRemoveTheQuery() {
        ResponseEntity<?> response = queryController.removeTheQuery(1L);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).isEqualTo("Query removed successfully!!");
    }
}
