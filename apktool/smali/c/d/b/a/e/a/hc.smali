.class public final synthetic Lc/d/b/a/e/a/hc;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/is1;


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:Lc/d/b/a/e/a/f8;


# direct methods
.method public constructor <init>(Ljava/lang/String;Lc/d/b/a/e/a/f8;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/hc;->a:Ljava/lang/String;

    iput-object p2, p0, Lc/d/b/a/e/a/hc;->b:Lc/d/b/a/e/a/f8;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)Lc/d/b/a/e/a/ct1;
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/a/hc;->a:Ljava/lang/String;

    iget-object v1, p0, Lc/d/b/a/e/a/hc;->b:Lc/d/b/a/e/a/f8;

    check-cast p1, Lc/d/b/a/e/a/ob;

    invoke-interface {p1, v0, v1}, Lc/d/b/a/e/a/ob;->M0(Ljava/lang/String;Lc/d/b/a/e/a/f8;)V

    invoke-static {p1}, Lc/d/b/a/e/a/hu0;->a(Ljava/lang/Object;)Lc/d/b/a/e/a/ct1;

    move-result-object p1

    return-object p1
.end method
