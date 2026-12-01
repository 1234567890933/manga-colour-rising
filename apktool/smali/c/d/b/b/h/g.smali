.class public Lc/d/b/b/h/g;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lb/b/h/i/g$a;


# instance fields
.field public final synthetic b:Lcom/google/android/material/bottomnavigation/BottomNavigationView;


# direct methods
.method public constructor <init>(Lcom/google/android/material/bottomnavigation/BottomNavigationView;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/b/h/g;->b:Lcom/google/android/material/bottomnavigation/BottomNavigationView;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Lb/b/h/i/g;Landroid/view/MenuItem;)Z
    .locals 1

    iget-object p1, p0, Lc/d/b/b/h/g;->b:Lcom/google/android/material/bottomnavigation/BottomNavigationView;

    .line 1
    iget-object p1, p1, Lcom/google/android/material/bottomnavigation/BottomNavigationView;->h:Lcom/google/android/material/bottomnavigation/BottomNavigationView$a;

    if-eqz p1, :cond_0

    .line 2
    invoke-interface {p2}, Landroid/view/MenuItem;->getItemId()I

    move-result p1

    iget-object v0, p0, Lc/d/b/b/h/g;->b:Lcom/google/android/material/bottomnavigation/BottomNavigationView;

    invoke-virtual {v0}, Lcom/google/android/material/bottomnavigation/BottomNavigationView;->getSelectedItemId()I

    move-result v0

    if-ne p1, v0, :cond_0

    iget-object p1, p0, Lc/d/b/b/h/g;->b:Lcom/google/android/material/bottomnavigation/BottomNavigationView;

    .line 3
    iget-object p1, p1, Lcom/google/android/material/bottomnavigation/BottomNavigationView;->h:Lcom/google/android/material/bottomnavigation/BottomNavigationView$a;

    .line 4
    invoke-interface {p1, p2}, Lcom/google/android/material/bottomnavigation/BottomNavigationView$a;->a(Landroid/view/MenuItem;)V

    const/4 p1, 0x1

    return p1

    :cond_0
    iget-object p1, p0, Lc/d/b/b/h/g;->b:Lcom/google/android/material/bottomnavigation/BottomNavigationView;

    .line 5
    iget-object p1, p1, Lcom/google/android/material/bottomnavigation/BottomNavigationView;->g:Lcom/google/android/material/bottomnavigation/BottomNavigationView$b;

    if-eqz p1, :cond_1

    .line 6
    check-cast p1, Ltech/maryandrew/mangacolorizer/MainActivity$b;

    .line 7
    invoke-interface {p2}, Landroid/view/MenuItem;->getItemId()I

    move-result p2

    iget-object p1, p1, Ltech/maryandrew/mangacolorizer/MainActivity$b;->a:Ltech/maryandrew/mangacolorizer/MainActivity;

    .line 8
    sget v0, Ltech/maryandrew/mangacolorizer/MainActivity;->r:I

    invoke-virtual {p1, p2}, Ltech/maryandrew/mangacolorizer/MainActivity;->z(I)V

    :cond_1
    const/4 p1, 0x0

    return p1
.end method

.method public b(Lb/b/h/i/g;)V
    .locals 0

    return-void
.end method
