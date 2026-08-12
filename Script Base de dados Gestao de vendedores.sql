-- MySQL Workbench Forward Engineering

SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0;
SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0;
SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='ONLY_FULL_GROUP_BY,STRICT_TRANS_TABLES,NO_ZERO_IN_DATE,NO_ZERO_DATE,ERROR_FOR_DIVISION_BY_ZERO,NO_ENGINE_SUBSTITUTION';

-- -----------------------------------------------------
-- Schema gestao_vendedor
-- -----------------------------------------------------

-- -----------------------------------------------------
-- Schema gestao_vendedor
-- -----------------------------------------------------
CREATE SCHEMA IF NOT EXISTS `gestao_vendedor` DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci ;
USE `gestao_vendedor` ;

-- -----------------------------------------------------
-- Table `gestao_vendedor`.`cliente`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `gestao_vendedor`.`cliente` (
  `idCliente` INT NOT NULL AUTO_INCREMENT,
  `nome` VARCHAR(30) NULL DEFAULT NULL,
  PRIMARY KEY (`idCliente`))
ENGINE = InnoDB
AUTO_INCREMENT = 5
DEFAULT CHARACTER SET = utf8mb4
COLLATE = utf8mb4_0900_ai_ci;


-- -----------------------------------------------------
-- Table `gestao_vendedor`.`fornecedor`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `gestao_vendedor`.`fornecedor` (
  `idFornecedor` INT NOT NULL AUTO_INCREMENT,
  `nome` VARCHAR(30) NULL DEFAULT NULL,
  `codigoFornecedor` INT NOT NULL,
  `contacto` INT NOT NULL,
  PRIMARY KEY (`idFornecedor`))
ENGINE = InnoDB
AUTO_INCREMENT = 17
DEFAULT CHARACTER SET = utf8mb4
COLLATE = utf8mb4_0900_ai_ci;


-- -----------------------------------------------------
-- Table `gestao_vendedor`.`log`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `gestao_vendedor`.`log` (
  `idLog` INT NOT NULL AUTO_INCREMENT,
  `dataHora` DATETIME NOT NULL,
  `acao` VARCHAR(100) NOT NULL,
  `descricao` VARCHAR(255) NULL DEFAULT NULL,
  `username` VARCHAR(30) NOT NULL,
  `perfil` VARCHAR(30) NOT NULL,
  PRIMARY KEY (`idLog`))
ENGINE = InnoDB
DEFAULT CHARACTER SET = utf8mb4
COLLATE = utf8mb4_0900_ai_ci;


-- -----------------------------------------------------
-- Table `gestao_vendedor`.`perfil`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `gestao_vendedor`.`perfil` (
  `idPerfil` INT NOT NULL AUTO_INCREMENT,
  `nomePerfil` VARCHAR(30) NOT NULL,
  `descricao` VARCHAR(100) NULL DEFAULT NULL,
  PRIMARY KEY (`idPerfil`),
  UNIQUE INDEX `nomePerfil` (`nomePerfil` ASC) VISIBLE)
ENGINE = InnoDB
AUTO_INCREMENT = 5
DEFAULT CHARACTER SET = utf8mb4
COLLATE = utf8mb4_0900_ai_ci;


-- -----------------------------------------------------
-- Table `gestao_vendedor`.`produto`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `gestao_vendedor`.`produto` (
  `idProduto` INT NOT NULL AUTO_INCREMENT,
  `nome` VARCHAR(30) NULL DEFAULT NULL,
  `codigoProduto` INT NOT NULL,
  `precoUnitario` DOUBLE NULL DEFAULT NULL,
  `unidadeMedida` VARCHAR(20) NULL DEFAULT NULL,
  `idFornecedor` INT NOT NULL,
  PRIMARY KEY (`idProduto`),
  INDEX `idFornecedor` (`idFornecedor` ASC) VISIBLE,
  CONSTRAINT `produto_ibfk_1`
    FOREIGN KEY (`idFornecedor`)
    REFERENCES `gestao_vendedor`.`fornecedor` (`idFornecedor`))
ENGINE = InnoDB
AUTO_INCREMENT = 5
DEFAULT CHARACTER SET = utf8mb4
COLLATE = utf8mb4_0900_ai_ci;


-- -----------------------------------------------------
-- Table `gestao_vendedor`.`utilizador`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `gestao_vendedor`.`utilizador` (
  `idUser` INT NOT NULL AUTO_INCREMENT,
  `nome` VARCHAR(30) NOT NULL,
  `apelido` VARCHAR(30) NOT NULL,
  `senha` VARCHAR(20) NOT NULL,
  `nivelAcesso` ENUM('USUARIO', 'SUPER-USUARIO', 'ADMINISTRADOR', 'AUDITOR') NOT NULL,
  `username` VARCHAR(30) NOT NULL,
  `idPerfil` INT NULL DEFAULT NULL,
  PRIMARY KEY (`idUser`),
  UNIQUE INDEX `username` (`username` ASC) VISIBLE)
ENGINE = InnoDB
AUTO_INCREMENT = 24
DEFAULT CHARACTER SET = utf8mb4
COLLATE = utf8mb4_0900_ai_ci;


-- -----------------------------------------------------
-- Table `gestao_vendedor`.`vendedor`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `gestao_vendedor`.`vendedor` (
  `codigoVendedor` INT NOT NULL AUTO_INCREMENT,
  `nome` VARCHAR(30) NULL DEFAULT NULL,
  `contacto` INT NULL DEFAULT NULL,
  `genero` VARCHAR(10) NULL DEFAULT NULL,
  `estadoCivil` VARCHAR(10) NULL DEFAULT NULL,
  `diasTrabalhados` INT NULL DEFAULT NULL,
  PRIMARY KEY (`codigoVendedor`))
ENGINE = InnoDB
AUTO_INCREMENT = 3
DEFAULT CHARACTER SET = utf8mb4
COLLATE = utf8mb4_0900_ai_ci;


-- -----------------------------------------------------
-- Table `gestao_vendedor`.`venda`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `gestao_vendedor`.`venda` (
  `idVenda` INT NOT NULL AUTO_INCREMENT,
  `dataVenda` DATE NULL DEFAULT NULL,
  `comissaoGerada` DOUBLE NULL DEFAULT NULL,
  `idCliente` INT NOT NULL,
  `codigoVendedor` INT NOT NULL,
  PRIMARY KEY (`idVenda`),
  INDEX `idCliente` (`idCliente` ASC) VISIBLE,
  INDEX `codigoVendedor` (`codigoVendedor` ASC) VISIBLE,
  CONSTRAINT `venda_ibfk_1`
    FOREIGN KEY (`idCliente`)
    REFERENCES `gestao_vendedor`.`cliente` (`idCliente`),
  CONSTRAINT `venda_ibfk_2`
    FOREIGN KEY (`codigoVendedor`)
    REFERENCES `gestao_vendedor`.`vendedor` (`codigoVendedor`))
ENGINE = InnoDB
AUTO_INCREMENT = 3
DEFAULT CHARACTER SET = utf8mb4
COLLATE = utf8mb4_0900_ai_ci;


-- -----------------------------------------------------
-- Table `gestao_vendedor`.`venda_produto`
-- -----------------------------------------------------
CREATE TABLE IF NOT EXISTS `gestao_vendedor`.`venda_produto` (
  `idVenda` INT NOT NULL,
  `idProduto` INT NOT NULL,
  `precoUnitario` DOUBLE NULL DEFAULT NULL,
  `quantidade` INT NULL DEFAULT NULL,
  PRIMARY KEY (`idVenda`, `idProduto`),
  INDEX `idProduto` (`idProduto` ASC) VISIBLE,
  CONSTRAINT `venda_produto_ibfk_1`
    FOREIGN KEY (`idVenda`)
    REFERENCES `gestao_vendedor`.`venda` (`idVenda`),
  CONSTRAINT `venda_produto_ibfk_2`
    FOREIGN KEY (`idProduto`)
    REFERENCES `gestao_vendedor`.`produto` (`idProduto`))
ENGINE = InnoDB
DEFAULT CHARACTER SET = utf8mb4
COLLATE = utf8mb4_0900_ai_ci;


SET SQL_MODE=@OLD_SQL_MODE;
SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS;
SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS;
