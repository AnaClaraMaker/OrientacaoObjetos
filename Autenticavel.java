package exerciciosPoo.exePoo;

public interface Autenticavel {
	boolean autenticar(String login, String senha);
	
/*Interface é um contrato
 * ela define o que uma classe deve fazer, mas não guarda estado, nem implementação principal 
 * do comportamento.
 * A interface diz: toda classe autenticável deve ter um método autenticar.
 * A palavra implements indica que a classe está assumindo esse contrato.
 * Por que a interface é útil?
 * porque várias casses diferentes podem implementar o mesmo comportamento:
 * usuário; 
 * administrador;
 * Sistema interno;
 * cliente;
 * todas podem ser autenticáveis.
 */





}
