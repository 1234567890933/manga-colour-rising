.class public Lc/d/b/b/o/p;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic b:Lc/d/b/b/o/o;


# direct methods
.method public constructor <init>(Lc/d/b/b/o/o;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/b/o/p;->b:Lc/d/b/b/o/o;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 1

    iget-object p1, p0, Lc/d/b/b/o/p;->b:Lc/d/b/b/o/o;

    .line 1
    iget-object v0, p1, Lc/d/b/b/o/o;->A0:Landroid/widget/Button;

    .line 2
    iget-object p1, p1, Lc/d/b/b/o/o;->p0:Lc/d/b/b/o/d;

    .line 3
    invoke-interface {p1}, Lc/d/b/b/o/d;->m()Z

    move-result p1

    invoke-virtual {v0, p1}, Landroid/widget/Button;->setEnabled(Z)V

    iget-object p1, p0, Lc/d/b/b/o/p;->b:Lc/d/b/b/o/o;

    .line 4
    iget-object p1, p1, Lc/d/b/b/o/o;->y0:Lcom/google/android/material/internal/CheckableImageButton;

    .line 5
    invoke-virtual {p1}, Lcom/google/android/material/internal/CheckableImageButton;->toggle()V

    iget-object p1, p0, Lc/d/b/b/o/p;->b:Lc/d/b/b/o/o;

    .line 6
    iget-object v0, p1, Lc/d/b/b/o/o;->y0:Lcom/google/android/material/internal/CheckableImageButton;

    .line 7
    invoke-virtual {p1, v0}, Lc/d/b/b/o/o;->I0(Lcom/google/android/material/internal/CheckableImageButton;)V

    .line 8
    iget-object p1, p0, Lc/d/b/b/o/p;->b:Lc/d/b/b/o/o;

    .line 9
    invoke-virtual {p1}, Lc/d/b/b/o/o;->G0()V

    return-void
.end method
