.class public final synthetic Lc/d/b/a/e/a/ub;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/sb;


# static fields
.field public static final a:Lc/d/b/a/e/a/sb;


# direct methods
.method public static constructor <clinit>()V
    .locals 1

    new-instance v0, Lc/d/b/a/e/a/ub;

    invoke-direct {v0}, Lc/d/b/a/e/a/ub;-><init>()V

    sput-object v0, Lc/d/b/a/e/a/ub;->a:Lc/d/b/a/e/a/sb;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final u(Lorg/json/JSONObject;)Ljava/lang/Object;
    .locals 2

    .line 1
    sget-object v0, Lc/d/b/a/e/a/wb;->a:Ljava/nio/charset/Charset;

    new-instance v0, Ljava/io/ByteArrayInputStream;

    invoke-virtual {p1}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object p1

    sget-object v1, Lc/d/b/a/e/a/wb;->a:Ljava/nio/charset/Charset;

    invoke-virtual {p1, v1}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/io/ByteArrayInputStream;-><init>([B)V

    return-object v0
.end method
