.class public Lc/d/b/b/i/b;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/b/t/p;


# instance fields
.field public final synthetic a:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;


# direct methods
.method public constructor <init>(Lcom/google/android/material/bottomsheet/BottomSheetBehavior;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/b/i/b;->a:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Landroid/view/View;Lb/i/j/a0;Lc/d/b/b/t/q;)Lb/i/j/a0;
    .locals 0

    iget-object p1, p0, Lc/d/b/b/i/b;->a:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    .line 1
    iget-object p3, p2, Lb/i/j/a0;->a:Lb/i/j/a0$j;

    invoke-virtual {p3}, Lb/i/j/a0$j;->f()Lb/i/d/b;

    move-result-object p3

    .line 2
    iget p3, p3, Lb/i/d/b;->d:I

    .line 3
    iput p3, p1, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->j:I

    .line 4
    iget-object p1, p0, Lc/d/b/b/i/b;->a:Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    const/4 p3, 0x0

    .line 5
    invoke-virtual {p1, p3}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->S(Z)V

    return-object p2
.end method
