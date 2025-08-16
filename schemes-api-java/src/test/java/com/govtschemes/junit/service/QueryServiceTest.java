package com.govtschemes.junit.service;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;

import com.govtschemes.entity.Member;
import com.govtschemes.entity.Query;
import com.govtschemes.entity.Scheme;
import com.govtschemes.repository.MemberRepository;
import com.govtschemes.repository.QueryRepository;
import com.govtschemes.repository.SchemeRepository;
import com.govtschemes.service.QueryService;

public class QueryServiceTest {

    @Mock
    private QueryRepository queryRepository;
    @Mock
    private MemberRepository memberRepository;
    @Mock
    private SchemeRepository schemeRepository;
    
    @InjectMocks
    private QueryService queryService;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.initMocks(this);
    }
    @Test
    public void testGetAllQueries() {
        Query query1 = new Query(1L, "Message1", "Reply1", new Scheme(), new Member());
        Query query2 = new Query(2L, "Message2", "Reply2", new Scheme(), new Member());
        List<Query> queries = Arrays.asList(query1, query2);
        Mockito.when(queryRepository.findAll()).thenReturn(queries);
        List<Query> result = queryService.getAllQueries();
        assertEquals(2, result.size());
    }
    @Test
    public void testGetSingleQuery() {
        Query query = new Query(1L, "Message1", "Reply1", new Scheme(), new Member());
        Mockito.when(queryRepository.findById(1L)).thenReturn(Optional.of(query));
        Query result = queryService.getSingleQuery(1L);
        assertEquals("Message1", result.getMessage());
    }
    @Test
    public void testGetAllQueriesByMember() {
        Member member = new Member();
        member.setId(1L);
        Query query1 = new Query(1L, "Message1", "Reply1", new Scheme(), member);
        Query query2 = new Query(2L, "Message2", "Reply2", new Scheme(), member);
        List<Query> queries = Arrays.asList(query1, query2);
        Mockito.when(memberRepository.findById(1L)).thenReturn(Optional.of(member));
        Mockito.when(queryRepository.findAllByMember(member)).thenReturn(queries);
        List<Query> result = queryService.getAllQueriesByMember(1L);
        assertEquals(2, result.size());
    }
    @Test
    public void testCreateQuery() {
        Member member = new Member();
        member.setId(1L);
        Scheme scheme = new Scheme();
        scheme.setId(1);
        Query query = new Query(null, "Message1", "Reply1", scheme, member);
        Mockito.when(memberRepository.findById(1L)).thenReturn(Optional.of(member));
        Mockito.when(schemeRepository.findById(1)).thenReturn(Optional.of(scheme));
        Mockito.when(queryRepository.existsByMember(member)).thenReturn(false);
        Mockito.when(queryRepository.existsByScheme(scheme)).thenReturn(false);
        Mockito.when(queryRepository.save(query)).thenReturn(query);
        Query result = queryService.createQuery(1L, 1, query);
        assertNotNull(result.getId());
    }
    @Test
    public void testUpdateQuery() {
        Query query = new Query(1L, "Message1", "Reply1", new Scheme(), new Member());
        Mockito.when(queryRepository.findById(1L)).thenReturn(Optional.of(query));
        Mockito.when(queryRepository.save(query)).thenReturn(query);
        Query updatedQuery = new Query(1L, "Message2", "Reply2", new Scheme(), new Member());
        Query result = queryService.updateQuery(1L, updatedQuery);
        assertEquals("Message2", result.getMessage());
    }
    @Test
    public void testDeleteQuery() {
        Query query = new Query();
        query.setId(1L);
        query.setReply(null); // set reply to null to test deleting a query without a reply
        Mockito.when(queryRepository.findById(1L)).thenReturn(Optional.of(query));
        Mockito.when(queryRepository.existsById(1L)).thenReturn(true);
        
        queryService.deleteQuery(1L);
        
        verify(queryRepository, times(1)).findById(1L);
        verify(queryRepository, times(1)).delete(query);
    }

}
