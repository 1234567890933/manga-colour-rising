.class public final synthetic Lc/d/b/a/e/a/dr0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/is1;


# instance fields
.field public final a:Lc/d/b/a/e/a/ec;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/ec;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/dr0;->a:Lc/d/b/a/e/a/ec;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)Lc/d/b/a/e/a/ct1;
    .locals 1

    iget-object v0, p0, Lc/d/b/a/e/a/dr0;->a:Lc/d/b/a/e/a/ec;

    check-cast p1, Lorg/json/JSONObject;

    invoke-virtual {v0, p1}, Lc/d/b/a/e/a/ec;->b(Ljava/lang/Object;)Lc/d/b/a/e/a/ct1;

    move-result-object p1

    return-object p1
.end method
