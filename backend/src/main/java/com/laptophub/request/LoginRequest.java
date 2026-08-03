package com.laptophub.request; import jakarta.validation.constraints.*; public record LoginRequest(@Email String email,@NotBlank String password){}
