package com.MRIH.internshipFinder.DTO.Request;

public class LangueDTOF {

        private Long id;
        private String langue;
        private String niveau;

        public LangueDTOF(Long id,String langue, String niveau) {
            this.id=id;
            this.langue = langue;
            this.niveau = niveau;
        }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getLangue() {
            return langue;
        }

        public void setLangue(String langue) {
            this.langue = langue;
        }

        public String getNiveau() {
            return niveau;
        }

        public void setNiveau(String niveau) {
            this.niveau = niveau;
        }
    }


