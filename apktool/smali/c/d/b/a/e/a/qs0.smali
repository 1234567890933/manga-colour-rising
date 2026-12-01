.class public final synthetic Lc/d/b/a/e/a/qs0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/is1;


# instance fields
.field public final a:Lc/d/b/a/e/a/r81;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/r81;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/qs0;->a:Lc/d/b/a/e/a/r81;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)Lc/d/b/a/e/a/ct1;
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/a/qs0;->a:Lc/d/b/a/e/a/r81;

    check-cast p1, Landroid/os/Bundle;

    .line 1
    sget-object v1, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v1, v1, Lc/d/b/a/a/v/u;->c:Lc/d/b/a/a/v/b/g1;

    .line 2
    invoke-virtual {v1, p1}, Lc/d/b/a/a/v/b/g1;->D(Landroid/os/Bundle;)Lorg/json/JSONObject;

    move-result-object p1

    invoke-virtual {v0, p1}, Lc/d/b/a/e/a/r81;->a(Ljava/lang/Object;)Lc/d/b/a/e/a/ct1;

    move-result-object p1

    return-object p1
.end method
