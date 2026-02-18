
/*
 * Copyright (c) 2024. Gaian Solutions Pvt. Ltd. All rights reserved.
 */
package com.example.grpc.model;

import com.fasterxml.jackson.annotation.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({"apiVersion", "kind", "metadata", "spec"})
@Data
@AllArgsConstructor
@NoArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
@Builder
public class InfraPipelineDto implements Serializable {

  private static final long serialVersionUID = 1L;


  private String apiVersion;

  private String kind;


  private Metadata metadata;


  private Spec spec;

  @Override
  public String toString() {
    return ToStringBuilder.reflectionToString(this, ToStringStyle.JSON_STYLE);
  }

  @JsonInclude(JsonInclude.Include.NON_NULL)
  @AllArgsConstructor
  @NoArgsConstructor
  @Data
  @Builder
  public static class Metadata implements Serializable {


    private String generateName;

    // A dynamic map to store additional fields
    private Map<String, Object> additionalFields = new HashMap<>();

    @JsonAnyGetter
    public Map<String, Object> getAdditionalFields() {
      return additionalFields;
    }

    @JsonAnySetter
    public void addField(String key, Object value) {
      additionalFields.put(key, value);
    }

    @Override
    public String toString() {
      return ToStringBuilder.reflectionToString(this, ToStringStyle.JSON_STYLE);
    }


  }

  @JsonInclude(JsonInclude.Include.NON_NULL)
  @AllArgsConstructor
  @NoArgsConstructor
  @Data
  @Builder
  public static class Spec implements Serializable {


    private String serviceAccountName;

    private Arguments arguments;

    private String entrypoint;

    private List<Template> templates;

    // A dynamic map to store additional fields
    private Map<String, Object> additionalFields = new HashMap<>();

    @Override
    public String toString() {
      return ToStringBuilder.reflectionToString(this, ToStringStyle.JSON_STYLE);
    }


    @JsonAnyGetter
    public Map<String, Object> getAdditionalFields() {
      return additionalFields;
    }

    @JsonAnySetter
    public void addField(String key, Object value) {
      additionalFields.put(key, value);
    }


    @JsonInclude(JsonInclude.Include.NON_NULL)
    @AllArgsConstructor
    @NoArgsConstructor
    @JsonIgnoreProperties(ignoreUnknown = true)
    @Data
    @Builder
    public static class Arguments implements Serializable {

      private static final long serialVersionUID = 1L;

      private List<Parameter> parameters;

      @Override
      public String toString() {
        return ToStringBuilder.reflectionToString(this, ToStringStyle.JSON_STYLE);
      }

      @JsonInclude(JsonInclude.Include.NON_NULL)
      @AllArgsConstructor
      @NoArgsConstructor
      @JsonIgnoreProperties(ignoreUnknown = true)
      @JsonPropertyOrder({"name", "value"})
      @Data
      @Builder
      public static class Parameter implements Serializable {

        private static final long serialVersionUID = 1L;

        private String name;

        private String value;

        @Override
        public String toString() {
          return ToStringBuilder.reflectionToString(this, ToStringStyle.JSON_STYLE);
        }


      }


    }

    @JsonInclude(JsonInclude.Include.NON_NULL)
    @AllArgsConstructor
    @NoArgsConstructor
    @JsonIgnoreProperties(ignoreUnknown = true)
    @JsonPropertyOrder({"name", "steps"})
    @Data
    @Builder
    public static class Template implements Serializable {

      private static final long serialVersionUID = 1L;


      private String name;

      private List<List<Step>> steps;

      private Resource resource;

      @Override
      public String toString() {
        return ToStringBuilder.reflectionToString(this, ToStringStyle.JSON_STYLE);
      }

      @JsonInclude(JsonInclude.Include.NON_NULL)
      @AllArgsConstructor
      @NoArgsConstructor
      @JsonIgnoreProperties(ignoreUnknown = true)
      @JsonPropertyOrder({"name", "templateRef"})
      @Data
      @Builder
      public static class Step implements Serializable {

        private static final long serialVersionUID = 1L;

        private String name;

        private TemplateRef templateRef;

        @Override
        public String toString() {
          return ToStringBuilder.reflectionToString(this, ToStringStyle.JSON_STYLE);
        }

        @JsonInclude(JsonInclude.Include.NON_NULL)
        @AllArgsConstructor
        @NoArgsConstructor
        @JsonIgnoreProperties(ignoreUnknown = true)
        @JsonPropertyOrder({"name", "template"})
        @Data
        @Builder
        public static class TemplateRef implements Serializable {

          private static final long serialVersionUID = 1L;

          private String name;

          private String template;

          @Override
          public String toString() {
            return ToStringBuilder.reflectionToString(this, ToStringStyle.JSON_STYLE);
          }

        }
      }

      @JsonInclude(JsonInclude.Include.NON_NULL)
      @AllArgsConstructor
      @NoArgsConstructor
      @JsonIgnoreProperties(ignoreUnknown = true)
      @JsonPropertyOrder({"action", "manifest"})
      @Data
      @Builder
      public static class Resource implements Serializable {

        private static final long serialVersionUID = 1L;

        private String action;

        private String manifest;

        @Override
        public String toString() {
          return ToStringBuilder.reflectionToString(this, ToStringStyle.JSON_STYLE);
        }
      }

    }
  }
}
