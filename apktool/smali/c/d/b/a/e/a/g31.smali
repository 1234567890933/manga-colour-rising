.class public final synthetic Lc/d/b/a/e/a/g31;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final b:Lc/d/b/a/e/a/k31;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/k31;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/g31;->b:Lc/d/b/a/e/a/k31;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    iget-object v0, p0, Lc/d/b/a/e/a/g31;->b:Lc/d/b/a/e/a/k31;

    .line 1
    iget-object v0, v0, Lc/d/b/a/e/a/k31;->d:Lc/d/b/a/e/a/a31;

    .line 2
    iget-object v0, v0, Lc/d/b/a/e/a/a31;->c:Lc/d/b/a/e/a/u40;

    const/4 v1, 0x6

    const/4 v2, 0x0

    .line 3
    invoke-static {v1, v2, v2}, Lb/v/c;->d1(ILjava/lang/String;Lc/d/b/a/e/a/xr2;)Lc/d/b/a/e/a/xr2;

    move-result-object v1

    invoke-interface {v0, v1}, Lc/d/b/a/e/a/u40;->Q(Lc/d/b/a/e/a/xr2;)V

    return-void
.end method
