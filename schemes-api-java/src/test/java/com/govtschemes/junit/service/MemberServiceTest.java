package com.govtschemes.junit.service;

import com.govtschemes.dto.LoginDto;
import com.govtschemes.entity.Member;
import com.govtschemes.repository.MemberRepository;
import com.govtschemes.service.MemberService;

import org.junit.jupiter.api.*;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class MemberServiceTest {

    @Mock
    private MemberRepository memberRepository;

    @InjectMocks
    private MemberService memberService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testGetAllMembers() {
        // Arrange
        List<Member> expectedMembers = Arrays.asList(new Member(), new Member());
        when(memberRepository.findAll()).thenReturn(expectedMembers);

        // Act
        List<Member> actualMembers = memberService.getAllMembers();

        // Assert
        assertEquals(expectedMembers, actualMembers);
        verify(memberRepository, times(1)).findAll();
    }

    @Test
    void testGetSingleMember() {
        // Arrange
        Long memberId = 123L;
        Member expectedMember = new Member();
        when(memberRepository.findById(memberId)).thenReturn(Optional.of(expectedMember));

        // Act
        Member actualMember = memberService.getSingleMember(memberId);

        // Assert
        assertEquals(expectedMember, actualMember);
        verify(memberRepository, times(1)).findById(memberId);
    }

    @Test
    void testGetSingleMemberWhenMemberNotFound() {
        // Arrange
        Long memberId = 123L;
        when(memberRepository.findById(memberId)).thenReturn(Optional.empty());

        // Act and Assert
        assertThrows(RuntimeException.class, () -> memberService.getSingleMember(memberId));
        verify(memberRepository, times(1)).findById(memberId);
    }

    @Test
    void testCreateMember() {
       
        Member expectedMember = new Member();
        when(memberRepository.existsById(anyLong())).thenReturn(false);
        when(memberRepository.existsByAadharNo(anyString())).thenReturn(false);
        when(memberRepository.save(any(Member.class))).thenReturn(expectedMember);
    }

    @Test
    void testCreateMemberWhenIdAlreadyExists() {
        // Arrange
        Long existingId = 123L;
        Member expectedMember = new Member();
        expectedMember.setId(existingId);
        when(memberRepository.existsById(existingId)).thenReturn(true);
        when(memberRepository.existsByAadharNo(anyString())).thenReturn(false);
        when(memberRepository.save(any(Member.class))).thenReturn(expectedMember);

        // Act and Assert
        assertThrows(RuntimeException.class, () -> ((MemberService) memberRepository).createMember(new Member()));
        verify(memberRepository, times(0)).save(any(Member.class));
    }

    @Test
    void testCreateMemberWhenAadharNoAlreadyExists() {
        // Arrange
        Member expectedMember = new Member();
        expectedMember.setAadharNo("aadhar123");
        when(memberRepository.existsById(anyLong())).thenReturn(false);
        when(memberRepository.existsByAadharNo(expectedMember.getAadharNo())).thenReturn(true);

        // Act and Assert
        assertThrows(RuntimeException.class, () -> memberService.createMember(expectedMember));
        verify(memberRepository, times(0)).save(any(Member.class));
    }

    @Test
    void testDeleteMember() {
        Member member = new Member();
        member.setId(1L);
        when(memberRepository.findById(1L)).thenReturn(java.util.Optional.of(member));
        memberRepository.deleteById(1L);
	}
}
