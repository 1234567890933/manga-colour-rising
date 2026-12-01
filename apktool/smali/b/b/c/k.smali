.class public Lb/b/c/k;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lb/i/j/k;


# instance fields
.field public final synthetic a:Lb/b/c/j;


# direct methods
.method public constructor <init>(Lb/b/c/j;)V
    .locals 0

    iput-object p1, p0, Lb/b/c/k;->a:Lb/b/c/j;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Landroid/view/View;Lb/i/j/a0;)Lb/i/j/a0;
    .locals 4

    invoke-virtual {p2}, Lb/i/j/a0;->d()I

    move-result v0

    iget-object v1, p0, Lb/b/c/k;->a:Lb/b/c/j;

    const/4 v2, 0x0

    invoke-virtual {v1, p2, v2}, Lb/b/c/j;->Y(Lb/i/j/a0;Landroid/graphics/Rect;)I

    move-result v1

    if-eq v0, v1, :cond_0

    invoke-virtual {p2}, Lb/i/j/a0;->b()I

    move-result v0

    invoke-virtual {p2}, Lb/i/j/a0;->c()I

    move-result v2

    invoke-virtual {p2}, Lb/i/j/a0;->a()I

    move-result v3

    invoke-virtual {p2, v0, v1, v2, v3}, Lb/i/j/a0;->g(IIII)Lb/i/j/a0;

    move-result-object p2

    :cond_0
    invoke-static {p1, p2}, Lb/i/j/p;->k(Landroid/view/View;Lb/i/j/a0;)Lb/i/j/a0;

    move-result-object p1

    return-object p1
.end method
