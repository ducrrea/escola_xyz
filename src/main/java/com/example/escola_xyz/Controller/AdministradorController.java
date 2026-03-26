package com.example.escola_xyz.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

import com.example.escola_xyz.MODEL.Administrador;
import com.example.escola_xyz.REPOSITORY.AdministradorRepository;
import com.example.escola_xyz.REPOSITORY.VerificaCadastroAdmRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.springframework.web.bind.annotation.PostMapping;


@Controller
public class AdministradorController {

    //permite a transformação de um obj java em entidade de banco de dados
    //cada obj criado vira uma linha no BD
    @Autowired
    AdministradorRepository ar;

    @Autowired
    VerificaCadastroAdmRepository vcar;

    //verificar acesso e cadastro
    boolean acessoAdm = false;

    //métodos
    //para navegar na pagina de cadastro
    @GetMapping("/cadastro-adm")
    public String acessoCadastroAdmPage(){
        return "cadastro/cadastro-adm";
    }

    //metodo para enviar cadastro adm
    @PostMapping("/cadastro-adm")
    public ModelAndView cadastrarAdmBD(Administrador adm, RedirectAttributes attributes){
        boolean verificarCpf = vcar.existsById(adm.getCpf());
        ModelAndView mv = new ModelAndView("redirect:/login-adm");
        if(verificarCpf){
            //obj adm -> pega as informações do formulario e cria um obj da classe adm
            ar.save(adm);
            String mensagem = "Cadastro realizado com sucesso";
            System.out.println(mensagem);
            attributes.addFlashAttribute("msg", mensagem);
            attributes.addFlashAttribute("classe", "verde");
        } else{// deu errado , pessoa não pode se cadastrar ( caso o CPF não esteja no PRE-CADASTRO)
            String mensagem = "Cadastro não Permitido";
            System.out.println(mensagem);
            attributes.addFlashAttribute("msg",mensagem);
            attributes.addFlashAttribute("classe","vermelho");
        }
        
        return mv;
    }

    //método para acessar (get) página de login do Adm
    @GetMapping("/login-adm")
    public String acessoLoginPageAdm() {
        return "login/login-adm";
    }
    
    //método para carregar a página interna após o login
    @PostMapping("acesso-adm")
    public ModelAndView acessoAdm(@RequestParam String cpf, @RequestParam String senha, RedirectAttributes attributes) {

        ModelAndView mv = new ModelAndView("redirect:/interna-adm");
        boolean verificaCpf = ar.existsById(cpf);
        boolean verificaSenha = ar.findByCpf(cpf).getSenha().equals(senha);//pego o cpf, solcito a senha e comparop com a senha digitada
        
        if(verificaCpf && verificaSenha){
            acessoAdm = true;
        }else{
            String mensagem = "CPF ou Senha Incorreto";
            System.out.println(mensagem);
            attributes.addFlashAttribute("msg",mensagem);
            attributes.addFlashAttribute("classe","vermelho");
            mv.setViewName("redirect:/login-adm");
        }
        
        return mv;
    }

    // acessar a página interna
    @GetMapping("/interna-adm")
    public ModelAndView acessoInternaPageAdm(RedirectAttributes attributes) {
        String vaiPara = "";
        if (acessoAdm){
            vaiPara = "interna/interna-adm";
        }else{
            String mensagem = "Acesso não permitido";
            System.out.println(mensagem);
            attributes.addFlashAttribute("msg",mensagem);
            attributes.addFlashAttribute("classe", "vermelha");
            vaiPara = "redirect:/login-adm";
        }
        ModelAndView mv = new ModelAndView(vaiPara);
        return mv;
    }
    

    
}
    
            
        
   
    
    