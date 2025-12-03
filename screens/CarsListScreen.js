import React, { useState } from "react";
import { View, FlatList, Text } from "react-native";
import SearchBar from "../components/SearchBar";
import Cars from "../data/Cars";

export default function FruitListScreen() {
  const [search, setSearch] = useState("");

  return (
    <View style={{ marginTop: 40, padding: 20 }}>
      <SearchBar value={search} onChange={setSearch} />

      <FlatList
        data={Cars.filter((item) =>
          item.toLowerCase().includes(search.toLowerCase())
        )}
        renderItem={({ item }) => (
          <Text style={{ padding: 10, backgroundColor: "#eee", marginTop: 5 }}>
            {item}
          </Text>
        )}
      />
    </View>
  );
}
