package com.example.mvc.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.mvc.model.Aluno;

@Controller
public class AlunoController {

    private List<Aluno> alunos = new ArrayList<>();

    // Este método mostra o formulário quando você acessa a página
    @GetMapping("/alunos")
    public String formulario() {
        return "alunos-form";
    }

    // Este método recebe os dados do formulário e salva o aluno
    @PostMapping("/alunos")
    public String cadastrar(
        @RequestParam String nome,
        @RequestParam String matricula,
        Model model
    ) {
        alunos.add(new Aluno(nome, matricula));
        model.addAttribute("alunos", alunos);
        return "alunos-lista";
    }
}