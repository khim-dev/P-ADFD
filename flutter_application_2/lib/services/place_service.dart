import 'dart:convert';
import 'package:http/http.dart' as http;
import '../models/place.dart';

class PlaceService {
  static const String baseUrl = "http://localhost:8080/api/places";

  Future<List<Place>> getAllPlaces() async {
    final response = await http.get(Uri.parse(baseUrl));
    if (response.statusCode == 200) {
      List<dynamic> body = jsonDecode(response.body);
      return body.map((item) => Place.fromJson(item)).toList();
    } else {
      throw Exception("Failed to load places");
    }
  }
}
