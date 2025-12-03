import React from "react";
import { TextInput } from "react-native";

export default function SearchBar({ value, onChange }) {
  return (
    <TextInput
      placeholder="search here"
      value={value}
      onChangeText={onChange}
      style={{
        borderWidth: 1,
        padding: 10,
        borderRadius: 8,
        marginBottom: 10,
      }}
    />
  );
}
