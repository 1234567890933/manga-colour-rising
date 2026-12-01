.class public final synthetic Lc/d/b/a/e/a/cs0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/gs0;


# instance fields
.field public final a:Lc/d/b/a/e/a/hs0;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/hs0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/cs0;->a:Lc/d/b/a/e/a/hs0;

    return-void
.end method


# virtual methods
.method public final a(Lc/d/b/a/e/a/xh;)Lc/d/b/a/e/a/ct1;
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/a/cs0;->a:Lc/d/b/a/e/a/hs0;

    .line 1
    iget-object v0, v0, Lc/d/b/a/e/a/hs0;->c:Lc/d/b/a/e/a/m92;

    invoke-interface {v0}, Lc/d/b/a/e/a/m92;->a()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lc/d/b/a/e/a/xs0;

    invoke-static {}, Landroid/os/Binder;->getCallingUid()I

    move-result v1

    invoke-virtual {v0, p1, v1}, Lc/d/b/a/e/a/xs0;->E3(Lc/d/b/a/e/a/xh;I)Lc/d/b/a/e/a/ct1;

    move-result-object p1

    return-object p1
.end method
