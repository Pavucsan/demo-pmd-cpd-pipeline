package com.pavucsan.demo;

public final class IntentionalPmdViolation {
    private void neverCalled() {
        System.out.println("PMD should report this unused private method");
    }

    private void neverCalled3() {
        System.out.println("PMD should report this unused private method");
    }

    private void neverCalled4() {
        System.out.println("PMD should report this unused private method");
    }

    private void neverCalled5() {
        System.out.println("PMD should report this unused private method");
    }

    private void neverCalled6() {
        System.out.println("PMD should report this unused private method");
    }
}

