
/*
 * Gaian Copyright Copyright (C) : Gaian Solutions Ltd
 */
package com.example.grpc.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import org.json.simple.JSONObject;

import java.io.Serializable;
import java.util.*;


@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@JsonInclude(Include.NON_EMPTY)
@JsonIgnoreProperties(ignoreUnknown = true)
public class Brick implements Serializable {

  private static final long serialVersionUID = 1L;

  private String brickId;

  private Integer draftVersion;

  private String name;

  private String description;

  private String brickConfigId;

  private JSONObject jsonInput;

  private InfraPipelineDto infraTemplate;

  private HandlerType handlerType;

  private Map<Color, Set<String>> tags;

  @Builder.Default
  private Set<String> universes = new HashSet<>();

  private String icon;

  @Builder.Default
  private Map<String, Object> additionalMetaData = new HashMap<>();

  private String thumbnail;

  private String category;

  @Builder.Default
  private List<String> categories = new ArrayList<>();

  @Override
  public String toString() {
    return ToStringBuilder.reflectionToString(this, ToStringStyle.JSON_STYLE);
  }
}
