.class public Ltech/maryandrew/mangacolorizer/BookActivity$b;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroid/view/View$OnTouchListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ltech/maryandrew/mangacolorizer/BookActivity;->onCreate(Landroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic b:Ltech/maryandrew/mangacolorizer/BookActivity;


# direct methods
.method public constructor <init>(Ltech/maryandrew/mangacolorizer/BookActivity;)V
    .locals 0

    iput-object p1, p0, Ltech/maryandrew/mangacolorizer/BookActivity$b;->b:Ltech/maryandrew/mangacolorizer/BookActivity;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onTouch(Landroid/view/View;Landroid/view/MotionEvent;)Z
    .locals 0

    iget-object p1, p0, Ltech/maryandrew/mangacolorizer/BookActivity$b;->b:Ltech/maryandrew/mangacolorizer/BookActivity;

    .line 1
    sget-boolean p2, Ltech/maryandrew/mangacolorizer/BookActivity;->F:Z

    invoke-virtual {p1}, Ltech/maryandrew/mangacolorizer/BookActivity;->z()V

    const/4 p1, 0x0

    return p1
.end method
