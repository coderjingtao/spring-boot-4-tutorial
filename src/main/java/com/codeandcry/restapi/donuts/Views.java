package com.codeandcry.restapi.donuts;

public class Views {

    public interface Summary {
    }
    public interface Public extends Summary {
    }
    public interface Internal extends Public {
    }
    public interface Admin extends Internal {
    }
}
