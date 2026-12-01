.class public final synthetic Lc/d/b/a/e/a/er0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/is1;


# instance fields
.field public final a:Lc/d/b/a/e/a/fr0;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/fr0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/er0;->a:Lc/d/b/a/e/a/fr0;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)Lc/d/b/a/e/a/ct1;
    .locals 3

    iget-object v0, p0, Lc/d/b/a/e/a/er0;->a:Lc/d/b/a/e/a/fr0;

    check-cast p1, Lorg/json/JSONObject;

    .line 1
    new-instance v1, Lc/d/b/a/e/a/hg1;

    new-instance v2, Lc/d/b/a/e/a/eg1;

    iget-object v0, v0, Lc/d/b/a/e/a/fr0;->c:Lc/d/b/a/e/a/mg1;

    invoke-direct {v2, v0}, Lc/d/b/a/e/a/eg1;-><init>(Lc/d/b/a/e/a/mg1;)V

    invoke-virtual {p1}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object p1

    new-instance v0, Ljava/io/StringReader;

    invoke-direct {v0, p1}, Ljava/io/StringReader;-><init>(Ljava/lang/String;)V

    invoke-static {v0}, Lc/d/b/a/e/a/gg1;->a(Ljava/io/Reader;)Lc/d/b/a/e/a/gg1;

    move-result-object p1

    invoke-direct {v1, v2, p1}, Lc/d/b/a/e/a/hg1;-><init>(Lc/d/b/a/e/a/eg1;Lc/d/b/a/e/a/gg1;)V

    invoke-static {v1}, Lc/d/b/a/e/a/hu0;->a(Ljava/lang/Object;)Lc/d/b/a/e/a/ct1;

    move-result-object p1

    return-object p1
.end method
