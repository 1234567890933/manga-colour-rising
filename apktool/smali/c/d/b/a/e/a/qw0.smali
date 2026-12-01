.class public final synthetic Lc/d/b/a/e/a/qw0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/is1;


# instance fields
.field public final a:Lc/d/b/a/e/a/sw0;

.field public final b:Landroid/view/View;

.field public final c:Lc/d/b/a/e/a/wf1;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/sw0;Landroid/view/View;Lc/d/b/a/e/a/wf1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/qw0;->a:Lc/d/b/a/e/a/sw0;

    iput-object p2, p0, Lc/d/b/a/e/a/qw0;->b:Landroid/view/View;

    iput-object p3, p0, Lc/d/b/a/e/a/qw0;->c:Lc/d/b/a/e/a/wf1;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)Lc/d/b/a/e/a/ct1;
    .locals 2

    iget-object p1, p0, Lc/d/b/a/e/a/qw0;->a:Lc/d/b/a/e/a/sw0;

    iget-object v0, p0, Lc/d/b/a/e/a/qw0;->b:Landroid/view/View;

    iget-object v1, p0, Lc/d/b/a/e/a/qw0;->c:Lc/d/b/a/e/a/wf1;

    .line 1
    iget-object p1, p1, Lc/d/b/a/e/a/sw0;->a:Landroid/content/Context;

    invoke-static {p1, v0, v1}, Lc/d/b/a/e/a/l00;->a(Landroid/content/Context;Landroid/view/View;Lc/d/b/a/e/a/wf1;)Lc/d/b/a/e/a/l00;

    move-result-object p1

    invoke-static {p1}, Lc/d/b/a/e/a/hu0;->a(Ljava/lang/Object;)Lc/d/b/a/e/a/ct1;

    move-result-object p1

    return-object p1
.end method
