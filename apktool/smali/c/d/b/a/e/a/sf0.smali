.class public final synthetic Lc/d/b/a/e/a/sf0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/f8;


# instance fields
.field public final a:Lc/d/b/a/e/a/uf0;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/uf0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/sf0;->a:Lc/d/b/a/e/a/uf0;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;Ljava/util/Map;)V
    .locals 1

    iget-object p2, p0, Lc/d/b/a/e/a/sf0;->a:Lc/d/b/a/e/a/uf0;

    check-cast p1, Lc/d/b/a/e/a/ir;

    .line 1
    invoke-static {p2}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    const-string v0, "Hiding native ads overlay."

    invoke-static {v0}, Lb/v/c;->s1(Ljava/lang/String;)V

    invoke-interface {p1}, Lc/d/b/a/e/a/ir;->J()Landroid/view/View;

    move-result-object p1

    const/16 v0, 0x8

    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    iget-object p1, p2, Lc/d/b/a/e/a/uf0;->c:Lc/d/b/a/e/a/ux;

    const/4 p2, 0x0

    .line 2
    iput-boolean p2, p1, Lc/d/b/a/e/a/ux;->g:Z

    return-void
.end method
