programa
{
	
	funcao inicio()
	{
		cadeia nome
		cadeia vegetariano
		cadeia dieta
		cadeia pagamento

		escreva("Digite seu nome: ")
		leia(nome)

		escreva("Olá, ", nome, ". Você é vegetariano? (sim/nao) \n")
		leia(vegetariano)

		escreva("Você está de dieta? (sim/nao) \n")
		leia(dieta)

			se(vegetariano == "sim" e dieta == "sim") 
			{
				escreva("Cliente: ", nome,"\nSugestão de prato: Salada. \n")			
			}
			
			senao se(vegetariano == "nao" e dieta == "sim")
			{
				escreva("Cliente: ", nome,"\nSugestão de prato: Frango grelhado. \n")			
			}
			
			senao se(vegetariano == "sim" e dieta == "nao")
			{		
				escreva("Cliente: ", nome,"\nSugestão de prato: Macarrão. \n")			
			}
			
			senao se(vegetariano == "nao" e dieta == "nao")
			{	
				escreva("Cliente: ", nome,"\nSugestão de prato: Feijoada. \n")			
			}
		
		escreva("Qual a forma de pagamento? (dinheiro/cartao) \n")
		leia(pagamento)

		se(pagamento == "dinheiro")
		{
			escreva("O cliente tem 15% de desconto.\n Volte sempre!")
		} senao escreva("Pagamento: Cartão.\n Volte sempre!")
		
		}		
}
/* $$$ Portugol Studio $$$ 
 * 
 * Esta seção do arquivo guarda informações do Portugol Studio.
 * Você pode apagá-la se estiver utilizando outro editor.
 * 
 * @POSICAO-CURSOR = 1070; 
 * @PONTOS-DE-PARADA = ;
 * @SIMBOLOS-INSPECIONADOS = ;
 * @FILTRO-ARVORE-TIPOS-DE-DADO = inteiro, real, logico, cadeia, caracter, vazio;
 * @FILTRO-ARVORE-TIPOS-DE-SIMBOLO = variavel, vetor, matriz, funcao;
 */